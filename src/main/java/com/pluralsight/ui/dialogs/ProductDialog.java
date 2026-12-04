package com.pluralsight.ui.dialogs;

import com.pluralsight.model.Product;

import java.util.Optional;

// Implemented by every "Add ..." pop-up, so OrderPanel can open any of them the same way
public interface ProductDialog {

    // Shows the dialog and waits for the customer. Empty if they cancelled.
    Optional<Product> showDialog();
}