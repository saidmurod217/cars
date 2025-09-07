package com.epam.assessment.cars.domain;

public abstract class Car {

    private String licensePlate;
    private Model model;
    private int distanceDriven;

    public Car(String licensePlate, Model model) {
        this.licensePlate = licensePlate;
        this.model = model;
    }

    public abstract void drive(int distance);

    public int getDistanceDriven() {
        return distanceDriven;
    }
    public void addDistance(int distance){
        this.distanceDriven += distance;
    }
    public Model getModel(){
        return model;
    }
}
