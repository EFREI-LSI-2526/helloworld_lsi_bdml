package com.jad.helloworld.view;

import com.jad.helloworld.controller.Order;

import java.util.List;
import java.util.Scanner;

public class View extends AbstractView<Character> {
    @Override
    public void displayMessage(final String message) {
        System.out.println(message);
    }

    @Override
    public Order askOrder() {
        Scanner scanner = new Scanner(System.in);
        return this.getOrderByAction(scanner.next().charAt(0));
    }


    @Override
    protected void initializeActionOrder(final List<Order> orders) {
        Scanner scanner = new Scanner(System.in);
        for (Order order : orders) {
            this.addToOrders(scanner.next().charAt(0), order);
        }
    }
}
