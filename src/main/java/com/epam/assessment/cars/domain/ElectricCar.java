package com.epam.assessment.cars.domain;

public class ElectricCar extends Car {

    private int batteryLevel;


    public ElectricCar(String licensePlate, ElectricModel electricModel, int batteryLevel) {
        super(licensePlate, electricModel);
        this.batteryLevel = batteryLevel;
    }
    public void updateBattery(int distance){
        ElectricModel model = (ElectricModel) super.getModel();
        double comsuption = model.getEnergyConsumption() / 100.0;
        batteryLevel -= (int)Math.round(distance * comsuption);
        if(batteryLevel < 0)
            throw new IllegalStateException();
    }

    @Override
    public void drive(int distance) {
        System.out.println("Driving for " + distance);
        System.out.println("Odometer: " + super.getDistanceDriven());
        System.out.println("BatteryLevel: " + batteryLevel);
        updateBattery(distance);
        System.out.println("BatteryComsuption ");
        addDistance(distance);
    }

    public int getBatteryLevel() {
        return batteryLevel;
    }
}
