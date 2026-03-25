package com.jad.helloworld.controller;

import com.jad.helloworld.model.IModel;
import com.jad.helloworld.view.IView;

import java.util.List;

public class Controller implements IController {

    private IModel model;
    private IView view;

    public IView getView() {
        return this.view;
    }

    @Override
    public void setView(final IView view) {
        this.view = view;
        this.view.setController(this);
    }

    public IModel getModel() {
        return this.model;
    }

    @Override
    public void setModel(final IModel model) {
        this.model = model;
    }

    @Override
    public void manageOrder(final Order order) {
        switch (order.id()) {
            case 2 -> this.view.displayMessage(this.model.getHello().toUpperCase());
            case 3 -> this.view.displayMessage(this.model.getHello().toLowerCase());
            default -> this.view.displayMessage(this.model.getHello());
        }
    }

    @Override
    public List<Order> getOrders() {
        return List.of(new Order(1, "Normal"),
                       new Order(2, "Upper"),
                       new Order(3, "Lower"));
    }

    @Override
    public void proceed() {
        if (this.model == null) throw new NullPointerException("Model is null");
        if (this.view == null) throw new NullPointerException("View is null");
        this.manageOrder(this.view.askOrder());
    }
}
