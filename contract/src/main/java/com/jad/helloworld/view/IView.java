package com.jad.helloworld.view;

import com.jad.helloworld.controller.IController;
import com.jad.helloworld.controller.Order;

public interface IView {

    void displayMessage(final String message);

    void setController(IController controller);

    Order askOrder();
}
