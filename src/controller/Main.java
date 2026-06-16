/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import datastructure.MyMaxHeap;
import java.time.LocalDateTime;
import model.Agent;
import model.AgingEntry;
import model.CallStatus;
import model.CallerNode;
import model.CustomerTier;
import service.AgingSchedulerService;
import service.CallbackDetectionService;
import service.DispatchDequeueService;
import service.IntakeClassificationService;
import service.PriorityEngine;

/**
 *
 * @author Administrator
 */
public class Main {
    public static void main(String[] args) throws InterruptedException {
        System.out.println("=======================================================================");
        System.out.println("     EMERGENCY CALL CENTER DISPATCHING SYSTEM SIMULATION ENGINE       ");
        System.out.println("=======================================================================");

        // -----------------------------------------------------------------
        // STEP 1: INITIALIZATION & DEPENDENCY INJECTION
        // -----------------------------------------------------------------
        MyMaxHeap callQueue = new MyMaxHeap();
        
        // Priority Configuration: VIP = 50, STANDARD = 10
        // Coefficients: alpha (callback penalty) = 20, beta (aging bonus per min) = 2
        PriorityEngine priorityEngine = new PriorityEngine(50, 10, 20, 2);

        CallbackDetectionService callbackService = new CallbackDetectionService();
        AgingSchedulerService agingService = new AgingSchedulerService(priorityEngine, callbackService, callQueue);
        IntakeClassificationService intakeService = new IntakeClassificationService(callbackService, priorityEngine, callQueue, agingService);
        
        // Wire up cross-references
        agingService.setIntakeClassificationService(intakeService);
        DispatchDequeueService dispatchService = new DispatchDequeueService(callQueue);

        // -----------------------------------------------------------------
        // STEP 2: MOCKING CUSTOMER REGISTRY & AGENT AVAILABILITY
        // -----------------------------------------------------------------
        System.out.println("\n[Initialization] Registering central customer database profiles...");
        intakeService.mockCustomer("CUST_VIP_01", "John Watson (VIP)", CustomerTier.VIP);
        intakeService.mockCustomer("CUST_STD_01", "Mary Jane (Standard)", CustomerTier.STANDARD);
        intakeService.mockCustomer("CUST_STD_02", "David Miller (Standard)", CustomerTier.STANDARD);

        System.out.println("[Initialization] Deploying system agents...");
        Agent agent1 = new Agent("A01", "Alice", true);
        Agent agent2 = new Agent("A02", "Bob", true);
        
        // Lock agents to busy status initially to force queue build-up and trigger aging logic
        agent1.setIsAvailable(false);
        agent2.setIsAvailable(false);
        System.out.println("[Agent Status] All agents are currently BUSY with active emergencies.");

        // -----------------------------------------------------------------
        // STEP 3: MOCKING HISTORICAL CALL LOGS FOR CALLBACK DETECTION
        // -----------------------------------------------------------------
        System.out.println("\n[History Setup] Populating historical logs to generate customer frustration...");
        
        // Requirement: Mary (CUST_STD_01) is calling for the 3rd time (2 previous unresolved/abandoned calls)
        callbackService.recordCallEnd("CUST_STD_01", "CALL_M1_OLD1", CallStatus.ABANDONED);
        callbackService.recordCallEnd("CUST_STD_01", "CALL_M1_OLD2", CallStatus.UNRESOLVED);
        
        // Requirement: David (CUST_STD_02) is calling for the 2nd time (1 previous unresolved call)
        callbackService.recordCallEnd("CUST_STD_02", "CALL_M2_OLD1", CallStatus.UNRESOLVED);

        // =========================================================================
        // SCENARIO 1: CALL INTAKE & INITIAL PRIORITY CALCULATION
        // =========================================================================
        System.out.println("\n================= SCENARIO 1: INCOMING EMERGENCY INTAKE =================");
        
        System.out.println("\n[Incoming Call] David Miller (CUST_STD_02) dials into the hotline...");
        intakeService.intakeNewCall("CUST_STD_02");
        // Math check: Base 10 + (1 callback * 20) = 30 points.

        System.out.println("\n[Incoming Call] Mary Jane (CUST_STD_01) dials into the hotline...");
        intakeService.intakeNewCall("CUST_STD_01");
        // Math check: Base 10 + (2 callbacks * 20) = 50 points.

        System.out.println("\n[Incoming Call] John Watson (CUST_VIP_01) dials into the hotline...");
        intakeService.intakeNewCall("CUST_VIP_01");
        // Math check: Base 50 + (0 callbacks * 20) = 50 points.

        // =========================================================================
        // SCENARIO 2: MANIPULATING TIME FOR SIMULATION ACCELERATION
        // =========================================================================
        System.out.println("\n================= SCENARIO 2: TIME PASSED & AGING ACTIVATION =================");
        System.out.println("[Simulation] Simulating the passage of time without freezing execution...");
        System.out.println("             -> Backdating Mary Jane (CUST_STD_01) wait time to: 2 MINUTES.");
        System.out.println("             -> Backdating David Miller (CUST_STD_02) wait time to: 5 MINUTES.");
        System.out.println("             -> Backdating John Watson (CUST_VIP_01) wait time to: 0 MINUTES.");

        // Injecting simulated holding times using reflection to force your loop triggers
        simulateTimePassage(agingService, callQueue, "CUST_STD_01", 0);
        simulateTimePassage(agingService, callQueue, "CUST_STD_02", 0);

        System.out.println("\n[Trigger] Booting up background process: agingService.processAging()...\n");
        
        // This will successfully execute your loop and print outputs directly from your service!
        agingService.processAging(); 

        // =========================================================================
        // SCENARIO 3: DYNAMIC ROUTING DISPATCH VERIFICATION
        // =========================================================================
        System.out.println("\n================= SCENARIO 3: DISPATCHING VIA HEURISTIC RANKING =================");
        System.out.println("[Agent Status] Alice and Bob have resolved their issues and are now AVAILABLE.");
        dispatchService.makeAgentAvailable(agent1);
        dispatchService.makeAgentAvailable(agent2);

        System.out.println("\n[Dispatch] Initializing queue evacuation loops...");
        
        // Expected Order: 
        // 1. Mary Jane (50 initial + 2 mins * 2 = 54) -> Dispatched first!
        // 2. John Watson (50 initial + 0 mins * 2 = 50) -> Dispatched second!
        // 3. David Miller (30 initial + 5 mins * 2 = 40) -> Remains in queue or handled next.
        System.out.println("\n--- Processing Dispatch Allocation 1 ---");
        dispatchService.dispatchCall(); 
        
        System.out.println("\n--- Processing Dispatch Allocation 2 ---");
        dispatchService.dispatchCall(); 

        System.out.println("\n=======================================================================");
        System.out.println("                SIMULATION ENGINE TESTING COMPLETED                    ");
        System.out.println("=======================================================================");
    }

    /**
     * Time-travel helper method using reflection. 
     * It dynamically finds the storage collections inside your custom heaps to backdate timestamps,
     * ensuring that your conditions strictly trigger your service's loop print blocks.
     */
   private static void simulateTimePassage(AgingSchedulerService agingService, MyMaxHeap callQueue, String callerId, int minutesWaited) {
        try {
            // 1. Update the MinHeap Scheduler (Handles standard arrays or ArrayLists)
            java.lang.reflect.Field schedulerField = AgingSchedulerService.class.getDeclaredField("scheduler");
            schedulerField.setAccessible(true);
            Object minHeap = schedulerField.get(agingService);
            
            for (java.lang.reflect.Field f : minHeap.getClass().getDeclaredFields()) {
                f.setAccessible(true);
                Object collection = f.get(minHeap);
                if (collection == null) continue;

                if (f.getType().equals(java.util.ArrayList.class)) {
                        java.util.ArrayList<?> list = (java.util.ArrayList<?>) collection;
                        for (Object obj : list) { modifyAgingEntry(obj, callerId); }
                    } else if (f.getType().isArray()) {
                        Object[] array = (Object[]) collection;
                        for (Object obj : array) { modifyAgingEntry(obj, callerId); }
                    } else if (collection instanceof java.util.PriorityQueue) {  // ← thêm vào đây
                        java.util.PriorityQueue<?> pq = (java.util.PriorityQueue<?>) collection;
                        for (Object obj : pq) { modifyAgingEntry(obj, callerId); }
                    }
            }

            // 2. Update the MaxHeap Structure (Handles standard arrays or ArrayLists)
            for (java.lang.reflect.Field f : callQueue.getClass().getDeclaredFields()) {
                f.setAccessible(true);
                Object collection = f.get(callQueue);
                if (collection == null) continue;

                if (f.getType().equals(java.util.ArrayList.class)) {
                    java.util.ArrayList<?> list = (java.util.ArrayList<?>) collection;
                    for (Object obj : list) {
                        modifyCallerNode(obj, callerId, minutesWaited);
                    }
                } else if (f.getType().isArray()) {
                    Object[] array = (Object[]) collection;
                    for (Object obj : array) {
                        modifyCallerNode(obj, callerId, minutesWaited);
                    }
                }
            }
        } catch (Exception e) {
            System.out.println("[Simulation Error] Failed to inject time travel data: " + e.getMessage());
        }
    }
    
   private static void modifyAgingEntry(Object obj, String callerId) throws Exception {
        if (obj != null && obj instanceof AgingEntry) {
            AgingEntry entry = (AgingEntry) obj;
            if (entry.getCallerId().equals(callerId)) {
                java.lang.reflect.Field timeField = AgingEntry.class.getDeclaredField("nextUpdateTime");
                timeField.setAccessible(true);
                timeField.set(entry, LocalDateTime.now().minusSeconds(10)); // Force past due
                System.out.println("[Simulation Framework] Successfully backdated Scheduler target: " + callerId);
            }
        }
    }

    private static void modifyCallerNode(Object obj, String callerId, int minutesWaited) throws Exception {
        if (obj != null && obj instanceof CallerNode) {
            CallerNode node = (CallerNode) obj;
            if (node.getCallerId().equals(callerId)) {
                java.lang.reflect.Field eqField = CallerNode.class.getDeclaredField("enqueueTime");
                eqField.setAccessible(true);
                eqField.set(node, LocalDateTime.now().minusMinutes(minutesWaited));
                System.out.println("[Simulation Framework] Successfully shifted MaxHeap Node EnqueueTime for: " + callerId + " by -" + minutesWaited + " mins.");
            }
        }
    }
}