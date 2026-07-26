package org.example.Basic;

public enum Singleton {
    INSTANCE;
    public void showMessage() {
        System.out.println("Singleton using Enum!");
    }
}
