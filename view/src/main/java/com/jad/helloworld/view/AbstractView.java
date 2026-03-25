package com.jad.helloworld.view;

import com.jad.helloworld.controller.IController;
import com.jad.helloworld.controller.Order;

import java.util.HashMap;
import java.util.List;

abstract class AbstractView<E> implements IView {
    private IController controller;
    private HashMap<E, Order> orders = new HashMap<>();

    protected void addToOrders(E action, Order order) {
        this.orders.put(action, order);
    }

    public IController getController() {
        return this.controller;
    }

    @Override
    public void setController(final IController controller) {
        this.controller = controller;
        this.initializeActionOrder(this.controller.getOrders());
    }

    protected abstract void initializeActionOrder(final List<Order> orders);

    protected Order getOrderByAction(final E action) {
        if (!this.orders.containsKey(action)) return this.orders.get(1);
        return this.orders.get(action);
    }
}
