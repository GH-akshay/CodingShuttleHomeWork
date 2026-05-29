package com.codingshuttle.akshay.week1homework;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
@Qualifier("chocolateFrosting")
public class ChocolateFrosting implements  Frosting {
    @Override
    public String getFrostingType() {
        return "Chocolate Frosting";
    }
}
