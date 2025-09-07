package com.epam.assessment.cars.domain;

public class Model implements Comparable<Model>{

    private String manufacturer;
    private String modelName;
    private int power;

    public Model(String manufacturer, String modelName, int power) {
        this.manufacturer = manufacturer;
        this.modelName = modelName;
        this.power = power;
    }

    public String getManufacturer() {
        return manufacturer;
    }

    public String getModelName() {
        return modelName;
    }

    public int getPower() {
        return power;
    }

    @Override
    public int compareTo(Model o) {
        int cmp = this.manufacturer.compareTo(o.manufacturer);
        if (cmp != 0) {
            return cmp;
        } else {
            return this.modelName.compareTo(o.modelName);
        }
    }
}
