package org.example;

public class AbstractFactoryPatternExample {
    
    // Abstract product family 1
    interface Button {
        void click();
    }
    
    // Abstract product family 2
    interface CheckBox {
        void check();
    }
    
    // Concrete products for Windows
    static class WindowsButton implements Button {
        @Override
        public void click() {
            System.out.println("Windows Button Clicked");
        }
    }
    
    static class WindowsCheckBox implements CheckBox {
        @Override
        public void check() {
            System.out.println("Windows CheckBox Checked");
        }
    }
    
    // Concrete products for Mac
    static class MacButton implements Button {
        @Override
        public void click() {
            System.out.println("Mac Button Clicked");
        }
    }
    
    static class MacCheckBox implements CheckBox {
        @Override
        public void check() {
            System.out.println("Mac CheckBox Checked");
        }
    }
    
    // Abstract factory
    interface GUIFactory {
        Button createButton();
        CheckBox createCheckBox();
    }
    
    // Concrete factory for Windows
    static class WindowsFactory implements GUIFactory {
        @Override
        public Button createButton() {
            return new WindowsButton();
        }
        
        @Override
        public CheckBox createCheckBox() {
            return new WindowsCheckBox();
        }
    }
    
    // Concrete factory for Mac
    static class MacFactory implements GUIFactory {
        @Override
        public Button createButton() {
            return new MacButton();
        }
        
        @Override
        public CheckBox createCheckBox() {
            return new MacCheckBox();
        }
    }
    
    // Client
    static class Application {
        private Button button;
        private CheckBox checkBox;
        
        public Application(GUIFactory factory) {
            button = factory.createButton();
            checkBox = factory.createCheckBox();
        }
        
        public void run() {
            button.click();
            checkBox.check();
        }
    }
    
    public static void main(String[] args) {

        System.out.println("=== Abstract Factory Pattern Example ===\n");
        
        // Create Windows GUI
        System.out.println("--- Windows GUI ---");
        GUIFactory windowsFactory = new WindowsFactory();
        Application windowsApp = new Application(windowsFactory);
        windowsApp.run();
        
        System.out.println();
        
        // Create Mac GUI
        System.out.println("--- Mac GUI ---");
        GUIFactory macFactory = new MacFactory();
        Application macApp = new Application(macFactory);
        macApp.run();
    }
}
