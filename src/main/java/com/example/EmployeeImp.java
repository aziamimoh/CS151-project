package com.example;

public class EmployeeImp extends Employee{

    public EmployeeImp(String name, int id, int skillLevel, boolean onSchedule){
        super(name, id, skillLevel, onSchedule);
    }
 
    // change only the super attributes
    // child class for employee, changes super attributes 
    // this class allows for easy extendability if we add in different employee types in the future

    @Override 
    public String getName() {
        return super.getName();
    }

    @Override 
    public int getId() {
        return super.getId();
    }

    @Override 
    public int getSkillLevel() {
        return super.getSkillLevel();
    }

    @Override 
    public void setSkillLevel(int skillLevel){
        super.setSkillLevel(skillLevel);
    }

    @Override 
    public boolean isOnSchedule(){
        return super.isOnSchedule();
    }

    @Override
    public void setOnSchedule(boolean onSchedule) {
        super.setOnSchedule(onSchedule);
    }

    @Override
	public EmployeeTaskManager getTaskManager() {
		return super.getTaskManager();
	}
}
