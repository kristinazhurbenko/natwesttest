package org.rest_api.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import static org.codehaus.groovy.runtime.DefaultGroovyMethods.round;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ObjectData {
    private int year = 2021;
    private double price = 2499.99;

    @JsonProperty("CPU model")
    private String cpuModel = "Apple M1 Pro";

    @JsonProperty("Hard disk size")
    private String hardDiskSize = "512GB";

    public double getPrice() {
        return round(price, 2);
    }
}
