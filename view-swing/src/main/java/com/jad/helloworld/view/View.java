package com.jad.helloworld.view;

import com.jad.helloworld.controller.Order;

import javax.swing.*;
import java.awt.event.KeyEvent;
import java.util.List;

public class View extends AbstractView<Integer> {
    @Override
    public void displayMessage(final String message) {
        JOptionPane.showMessageDialog(null, message);
    }

    @Override
    public Order askOrder() {
        return null;
    }

    @Override
    protected void initializeActionOrder(final List<Order> orders) {
        for (Order order : orders) {
            this.addToOrders(KeyEvent.getExtendedKeyCodeForChar(order.id()), order);
        }
    }
}
