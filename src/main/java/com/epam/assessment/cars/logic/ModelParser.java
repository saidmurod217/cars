package com.epam.assessment.cars.logic;

import com.epam.assessment.cars.domain.ElectricModel;
import com.epam.assessment.cars.domain.Model;
import com.epam.assessment.cars.domain.RegularModel;

public class ModelParser {
    public static Model parse(String line) {
        String[] words = line.split(",");
        if( !(words[0].equals("Regular") || words[0].equals("Electric")) ) {
            throw new IllegalArgumentException("Unknown type: " + words[0]);
        }
        if (words.length != 6) {
            throw new IllegalArgumentException("Invalid number of parameters. Expected 6, received: " + words.length);
        }
        if (words[0].equals("Regular")) {
            return new RegularModel(words[1], words[2], Integer.parseInt(words[3]), Integer.parseInt(words[4]), Double.parseDouble(words[5]));
        } else
            return new ElectricModel(words[1], words[2], Integer.parseInt(words[3]), Integer.parseInt(words[4]), Integer.parseInt(words[5]));
    }
}
