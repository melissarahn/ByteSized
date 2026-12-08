/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.bytesized.model.user;

/**
 *
 * @author melissarahn
 */
public class StandardUser extends UserProfile {
    private double waterGoal;
    private int dailyActivityMinutes;
    
    public StandardUser(String id, String name, String[] affirmativeStatements, double waterGoal, int dailyActivityMinutes) {
        super(id, name, affirmativeStatements);
        this.waterGoal = waterGoal;
        this.dailyActivityMinutes = dailyActivityMinutes;
    }
     
    @Override
    public String getRestrictions() {
        return "Standard balanced diet without custom clinical restrictions.";
    }
    
    public double getWaterGoal(){
        return waterGoal;
    }
    
    public int getDailyActivityMinutes() {
        return dailyActivityMinutes;
    }
    
}
