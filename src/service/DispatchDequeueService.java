/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service;

import datastructure.MyArrayDeque;
import datastructure.MyMaxHeap;
import model.Agent;
import model.CallerNode;

/**
 *
 * @author Administrator
 */
public class DispatchDequeueService {
    private MyMaxHeap callQueue;
    private final MyArrayDeque<Agent> agentPool = new MyArrayDeque<>();

    public DispatchDequeueService(MyMaxHeap callQueue) {
        this.callQueue = callQueue;
    }
    
    public void dispatchCall() {
        if (!callQueue.isEmpty() && !agentPool.isEmpty()) {
            
            CallerNode urgentCaller = callQueue.dequeue();
            
            Agent availableAgent = agentPool.pollFirst();
            
            availableAgent.setIsAvailable(false);
            
            System.out.println("[Dispatch] >>> CONNECT SUCESSFULLY <<<");
            System.out.println("   - Customer: ID [" + urgentCaller.getCallerId() 
                               + "] (Current Priority Point: " + urgentCaller.getPriorityScore() + ")");
            System.out.println("   - Handle by Agent: [" + availableAgent.getFullName()
                               + "] (ID: " + availableAgent.getAgentId() + ")");
            
        } else {
            if (callQueue.isEmpty()) {
                System.out.println("[Dispatch] Empty. No waiting call.");
            } else {
                System.out.println("[Dispatch] All agents are busy.");
            }
        }
    }
    
    public void makeAgentAvailable(Agent agent) {
        if (agent == null) {
            System.out.println("[Error] Invalid Agent.");
            return;
        }
        
        agent.setIsAvailable(true);
        
        agentPool.addLast(agent);
        
        System.out.println("[Agent Pool] Agent [" + agent.getFullName() + "] log in / end current call " 
                           + "Move to the last of available queue.");
    }
    
    public int getAvailableAgentsCount() {
        return agentPool.size();
    }

    public MyArrayDeque<Agent> getAgentPool() {
        return agentPool;
    }
}
