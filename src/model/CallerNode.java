/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.time.LocalDateTime;

/**
 *
 * @author Administrator
 */
public class CallerNode implements Comparable<CallerNode>{
    private String callerId;
    private int priorityScore;
    private LocalDateTime enqueueTime;

    public CallerNode(String callerId, int priorityScore, LocalDateTime enqueueTime) {
        this.callerId = callerId;
        this.priorityScore = priorityScore;
        this.enqueueTime = enqueueTime;
    }

    public String getCallerId() {
        return callerId;
    }

    public void setCallerId(String callerId) {
        this.callerId = callerId;
    }

    public int getPriorityScore() {
        return priorityScore;
    }

    public void setPriorityScore(int priorityScore) {
        this.priorityScore = priorityScore;
    }

    public LocalDateTime getEnqueueTime() {
        return enqueueTime;
    }

    public void setEnqueueTime(LocalDateTime enqueueTime) {
        this.enqueueTime = enqueueTime;
    }
    
    
    @Override
    public int compareTo(CallerNode cN){
        return Integer.compare(cN.priorityScore, this.priorityScore);
    }
}
