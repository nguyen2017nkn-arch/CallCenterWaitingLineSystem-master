/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service;

import model.CustomerTier;

/**
 *
 * @author Administrator
 */
public class PriorityEngine {

    // Tuning coefficients
    private final int alpha; // Weight multiplier per unresolved callback (C)
    private final int beta;  // Weight multiplier per minute of wait time (T)

    private final int vipWeight;
    private final int standardWeight;

    public PriorityEngine(int vipWeight, int standardWeight, int alpha, int beta) {
        this.vipWeight = vipWeight;
        this.standardWeight = standardWeight;
        this.alpha = alpha;
        this.beta = beta;
    }

    // P = W_tier + (alpha * C) + (beta * T)
    public int calculatePriority(CustomerTier tier, int callbackCount, int waitTimeInMinutes) {
        int wTier = getBaseWeight(tier);
        int callbackBonus = this.alpha * callbackCount;
        int waitTimeBonus = this.beta * waitTimeInMinutes;
        return wTier + callbackBonus + waitTimeBonus;
    }

    private int getBaseWeight(CustomerTier tier) {
        if (tier == null) {
            return this.standardWeight; // Fallback for safety
        }
        
        switch (tier) {
            case VIP:
                return this.vipWeight;
            case STANDARD:
            default:
                return this.standardWeight;
        }
    }
}
