package com.jad;

import com.jad.helloworld.controller.Controller;
import com.jad.helloworld.controller.IController;
import com.jad.helloworld.model.IModel;
import com.jad.helloworld.model.ModelFR;
import com.jad.helloworld.view.IView;
import com.jad.helloworld.view.View;

public class Main {
    public static void main(String[] args) {
        IController controller = new Controller();
        IModel model = new ModelFR();
        IView view = new View();
        controller.setModel(model);
        controller.setView(view);
        controller.proceed();
    }
}