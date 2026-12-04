package com.pluralsight;

import org.junit.jupiter.api.Test;
import com.pluralsight.Util;
import com.pluralsight.HomeScreen;

import java.io.ByteArrayInputStream;

import static org.junit.jupiter.api.Assertions.*;

class HomeScreenTest{

    @Test
    void test_homeScreenDisplay() {
        //Testing different options for the homescreen menu
        String userInputs = " \ns\n5\n1\n0\n0";
        System.setIn(new ByteArrayInputStream(userInputs.getBytes()));
        HomeScreen homeScreen = new HomeScreen();
        homeScreen.homeScreenDisplay();
    }
}