package com.jad.helloworld.controller;

import com.jad.helloworld.model.IModel;
import com.jad.helloworld.view.IView;

import java.util.List;

public interface IController {
    void setView(IView view);

    void setModel(IModel model);

    void manageOrder(final Order order);

    List<Order> getOrders();

    void proceed();
}
