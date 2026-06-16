 /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service;

import datastructure.MyHashMap;
import datastructure.MyLinkedList;
import java.time.LocalDateTime;
import model.CallStatus;
import model.CallRecord;

/**
 *
 * @author Administrator
 */
public class CallbackDetectionService {
    MyHashMap<String, MyLinkedList<CallRecord>> history = new MyHashMap<>();

    public CallbackDetectionService() {
    }
    
    
    public int getRecentCallbackCount(String callerId){
        // Only count for 24h 
        MyLinkedList<CallRecord> recentCalls = new MyLinkedList<>();
        recentCalls = history.get(callerId);
        
        if (recentCalls == null || recentCalls.isEmpty()) return 0;
        
        // avoid lamda constraint
        int count[] = {0};
        
        LocalDateTime twentyFourHoursAgo = LocalDateTime.now().minusHours(24);
        recentCalls.forEach(call -> {
            if (call.getTimestamp().isAfter(twentyFourHoursAgo) && (call.getStatus() == CallStatus.ABANDONED || call.getStatus() == CallStatus.UNRESOLVED)){
                count[0]++;
            }
        });
        
        return count[0];
    }
    
    public void recordCallEnd(String callerId, String callId, CallStatus status) {
        // Validation guards
        if (callerId == null || callId == null || status == null) {
            System.out.println("[Error] Invalid data mapping. Cannot record call end.");
            return;
        }

        // 1. Create a new call record with the current timestamp
        CallRecord newRecord = new CallRecord(callId, LocalDateTime.now(), status);

        // 2. ComputeIfAbsent
        MyLinkedList<CallRecord> log = this.history.get(callerId);
        if (log == null){
            history.put(callerId, new MyLinkedList<>());
        }

        // 3. Add the new record to the FRONT of the LinkedList.
        this.history.get(callerId).addFirst(newRecord);

        System.out.println("[History Log] Recorded call [" + callId + "] for customer [" 
                            + callerId + "] with status: " + status);
    }
}
