package com.epam.assessment.cars.logic;

import com.epam.assessment.cars.domain.ElectricModel;
import com.epam.assessment.cars.domain.Model;
import com.epam.assessment.cars.domain.RegularModel;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ModelsCollection {
    List<Model> list = new ArrayList<>();

    public void readFromFile(String filePath){
        String line = "";
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            while ((line = br.readLine()) != null) {
                list.add(ModelParser.parse(line));
            }
        } catch (IOException e) {
            throw new RuntimeException( "Error occurred while reading file: " + filePath);
        }

    }

    public Optional<Model> getModel(String manufacturer, String modelName) {
        for (var model : list){
            if (model.getModelName().equals(modelName) && model.getManufacturer().equals(manufacturer)) {
                return Optional.of(model);
            }
        }
        return Optional.empty();
    }

    public List<ElectricModel> getElectricModelsByBatteryCapacity(int batteryCapacityLimit) {
        List<ElectricModel> list1 = new ArrayList<>();

        for (var car : list) {
            if(car instanceof RegularModel) continue;
            if (((ElectricModel)car).getBatteryCapacity() >= batteryCapacityLimit) {
                list1.add((ElectricModel) car);
            }
        }
        list1.sort(null);
        return list1;
    }
}
