package me.formercanuck.engine;

import me.formercanuck.collapsedfactory.CollapsedFactory;
import me.formercanuck.engine.utils.Constants;

public class App {

    private WindowManager windowManager;
    private CollapsedFactory collapsedFactory;

    private void init() {
        windowManager = new WindowManager(Constants.WINDOW_TITLE, 1600, 900, false);
        collapsedFactory = new CollapsedFactory(windowManager);
        EngineManager engineManager = new EngineManager(windowManager, collapsedFactory);

        try {
            engineManager.start();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new App().init();
    }
}
