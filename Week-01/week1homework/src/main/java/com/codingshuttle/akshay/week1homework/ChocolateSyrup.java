package com.codingshuttle.akshay.week1homework;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
@Qualifier("chocolateSyrup")
public class ChocolateSyrup implements  Syrup {
    @Override
    public String getSyrupType() {
        return "Chocolate Syrup";
    }
}
