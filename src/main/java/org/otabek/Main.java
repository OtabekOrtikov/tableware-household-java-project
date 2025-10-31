package org.otabek;

import org.otabek.controller.MainController;
import org.otabek.view.TablewareView;

public class Main {
    public static void main(String[] args) {
        while (MainController.isWorking()) {
            TablewareView.app();
        }
    }
}
