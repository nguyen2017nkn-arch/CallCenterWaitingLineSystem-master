/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service;

import datastructure.MyMaxHeap;
import datastructure.MyMinHeap;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import model.AgingEntry;
import model.CallerNode;
import model.CallerProfile;
import model.CustomerTier;

/**
 *
 * @author Administrator
 */
public class AgingSchedulerService {
    private final MyMinHeap<AgingEntry> scheduler = new MyMinHeap<>();
    
    private final int AGING_INTERVAL_MINUTES = 1;
    private IntakeClassificationService ics;
    private PriorityEngine pe;
    private CallbackDetectionService cds;
    private MyMaxHeap callQueue;

    public AgingSchedulerService(PriorityEngine pe, CallbackDetectionService cds, MyMaxHeap callQueue) {
        this.pe = pe;
        this.cds = cds;
        this.callQueue = callQueue;
    }

    public void setIntakeClassificationService(IntakeClassificationService ics){
        this.ics = ics;
    }
    
    // register a new customer for scheduler
    public void registerCaller(String callerId){
        LocalDateTime nextUpdate = LocalDateTime.now().plusMinutes(1);
        AgingEntry newEntry = new AgingEntry(callerId, nextUpdate);
        scheduler.enqueue(newEntry);
    }
    
    public void processAging(){
        LocalDateTime now = LocalDateTime.now();
        while (scheduler.peek() != null && !scheduler.peek().getNextUpdateTime().isAfter(now)){
            // peek = view only
            AgingEntry entry = scheduler.poll();
            // poll = view and remove
            String callerId = entry.getCallerId();
            
            LocalDateTime enqueueTime = callQueue.getEnqueueTime(callerId);
            CustomerTier tier = ics.getCustomerTier(callerId);
            int callbackCount = cds.getRecentCallbackCount(callerId);
            int waitTimeMinutes = (int) ChronoUnit.MINUTES.between(enqueueTime, now);
            int newScore = pe.calculatePriority(tier, callbackCount, waitTimeMinutes);
            
            callQueue.updatePriority(callerId, newScore);

            System.out.println("[Aging Scheduler] Customer [" + callerId + "] has waited for " 
                               + waitTimeMinutes + " minutes. Priority point changes: " + newScore);
            LocalDateTime nextUpdate = now.plusMinutes(AGING_INTERVAL_MINUTES);
            scheduler.offer(new AgingEntry(callerId, nextUpdate));
            System.out.println("[Aging Scheduler] Scheduler is rearranging queue");
        }
    }
}
