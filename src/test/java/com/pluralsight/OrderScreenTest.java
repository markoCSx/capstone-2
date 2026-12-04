package com.pluralsight;

import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;

import static org.junit.jupiter.api.Assertions.*;

class OrderScreenTest {

    @Test
    void test_orderScreenDisplay() {
        //testing all option menus
        String userInputs = " \ns\n99\n1\n0\n2\n0\n3\nn\n4\n0\n5\n0\n0\n0";
        System.setIn(new ByteArrayInputStream(userInputs.getBytes()));
        OrderScreen orderScreen = new OrderScreen();
        orderScreen.orderScreenDisplay();
    }

    @Test
    void test_drink_orderScreenDisplay() {
        //testing drink menu
        String userInputs = "2\ns\n99\n1\ns\n0\n2\n0\n3\n0\n4\n0\n5\ns\n2\ny\n0";
        System.setIn(new ByteArrayInputStream(userInputs.getBytes()));
        OrderScreen orderScreen = new OrderScreen();
        orderScreen.orderScreenDisplay();
    }
    @Test
    void test_remove_item_orderScreenDisplay() {
        //testing drink menu
        String userInputs = "5\ns\n2\n3\n3\ny\n5\ns\n5\n99\n5\n1\n5\n0\n0";
        System.setIn(new ByteArrayInputStream(userInputs.getBytes()));
        OrderScreen orderScreen = new OrderScreen();
        orderScreen.orderScreenDisplay();
    }
}
