/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service;

import datastructure.MyHashMap;
import datastructure.MyMaxHeap;
import java.time.LocalDateTime;
import model.CallerNode;
import model.CallerProfile;
import model.CustomerTier;

/**
 *
 * @author Administrator
 */
public class IntakeClassificationService {
    private MyHashMap<String, CallerProfile> profileList = new MyHashMap<>();
    private CallbackDetectionService cds;
    private PriorityEngine pe;
    private MyMaxHeap callQueue;
    private AgingSchedulerService agss;

    public void mockCustomer(String callerId, String fullName, CustomerTier tỉer){
        profileList.put(callerId, new CallerProfile(callerId, fullName, tỉer));
    }
    
    public IntakeClassificationService(CallbackDetectionService cds, PriorityEngine pe, MyMaxHeap callQueue, AgingSchedulerService agss) {
        this.cds = cds;
        this.pe = pe;
        this.callQueue = callQueue;
        this.agss = agss;
    }

    public void intakeNewCall(String callerId){
        CallerProfile profile = profileList.get(callerId);
        if (profile != null){
            int callbackCount = cds.getRecentCallbackCount(callerId);
            int priorityPoint;
            priorityPoint = pe.calculatePriority(profile.getTier(), callbackCount, 0);
            CallerNode newNode = new CallerNode(callerId, priorityPoint, LocalDateTime.now());
            callQueue.enqueue(newNode);
            System.out.println("[Intake] The call is added to queue");
            agss.registerCaller(callerId);
            System.out.println("[Intake] The call is registered to scheduler");
        }
    }
    
    public CustomerTier getCustomerTier(String callerId){
        CallerProfile profile = profileList.get(callerId);
        if (profile == null) return CustomerTier.STANDARD;
        else return profile.getTier();
    }
}
