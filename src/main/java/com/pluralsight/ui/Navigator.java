package com.pluralsight.ui;

// Panels use this to ask for a screen change without knowing about MainFrame
public interface Navigator {
    void showScreen(ScreenName name);
}