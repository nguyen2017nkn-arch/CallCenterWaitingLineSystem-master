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
public class AgingEntry implements Comparable<AgingEntry>{
    private String callerId;
    private LocalDateTime nextUpdateTime;

    public AgingEntry(String callerId, LocalDateTime nextUpdateTime) {
        this.callerId = callerId;
        this.nextUpdateTime = nextUpdateTime;
    }

    public String getCallerId() {
        return callerId;
    }

    public void setCallerId(String callerId) {
        this.callerId = callerId;
    }

    public LocalDateTime getNextUpdateTime() {
        return nextUpdateTime;
    }

    public void setNextUpdateTime(LocalDateTime nextUpdateTime) {
        this.nextUpdateTime = nextUpdateTime;
    }
     @Override
     public int compareTo(AgingEntry o){
         if (o == null) return 1;
         return this.nextUpdateTime.compareTo(o.nextUpdateTime);
     }
    
}
