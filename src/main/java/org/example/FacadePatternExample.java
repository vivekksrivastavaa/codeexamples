package org.example;

public class FacadePatternExample {

    // Complex subsystem components
    static class Lights {
        public void on() {
            System.out.println("Lights turned ON");
        }

        public void off() {
            System.out.println("Lights turned OFF");
        }
    }

    static class TV {
        public void on() {
            System.out.println("TV turned ON");
        }

        public void off() {
            System.out.println("TV turned OFF");
        }

        public void setChannel(int channel) {
            System.out.println("TV channel set to " + channel);
        }
    }

    static class AirConditioner {
        public void on() {
            System.out.println("AC turned ON");
        }

        public void off() {
            System.out.println("AC turned OFF");
        }

        public void setTemperature(int temp) {
            System.out.println("AC temperature set to " + temp + " degrees");
        }
    }

    static class Stereo {
        public void on() {
            System.out.println("Stereo turned ON");
        }

        public void off() {
            System.out.println("Stereo turned OFF");
        }

        public void setVolume(int volume) {
            System.out.println("Stereo volume set to " + volume);
        }
    }

    static class DoorLock {
        public void lock() {
            System.out.println("Door LOCKED");
        }

        public void unlock() {
            System.out.println("Door UNLOCKED");
        }
    }

    // Facade - provides simplified interface
    static class SmartHomeFacade {
        private Lights lights;
        private TV tv;
        private AirConditioner ac;
        private Stereo stereo;
        private DoorLock doorLock;

        public SmartHomeFacade() {
            this.lights = new Lights();
            this.tv = new TV();
            this.ac = new AirConditioner();
            this.stereo = new Stereo();
            this.doorLock = new DoorLock();
        }

        // Simple methods that combine multiple subsystem calls
        public void movieMode() {
            System.out.println("\n--- Activating Movie Mode ---");
            lights.off();
            tv.on();
            tv.setChannel(50);
            stereo.on();
            stereo.setVolume(70);
            ac.on();
            ac.setTemperature(22);
        }

        public void sleepMode() {
            System.out.println("\n--- Activating Sleep Mode ---");
            lights.off();
            tv.off();
            stereo.off();
            ac.on();
            ac.setTemperature(20);
            doorLock.lock();
        }

        public void partyMode() {
            System.out.println("\n--- Activating Party Mode ---");
            lights.on();
            tv.off();
            stereo.on();
            stereo.setVolume(100);
            ac.on();
            ac.setTemperature(24);
        }

        public void leaveHomeMode() {
            System.out.println("\n--- Leaving Home Mode ---");
            lights.off();
            tv.off();
            stereo.off();
            ac.off();
            doorLock.lock();
        }

        public void welcomeMode() {
            System.out.println("\n--- Welcome Mode ---");
            lights.on();
            tv.on();
            ac.on();
            ac.setTemperature(22);
            doorLock.unlock();
        }
    }

    public static void main(String[] args) {
        System.out.println("=== Facade Pattern Example ===");
        System.out.println("Smart Home System using Facade\n");

        SmartHomeFacade smartHome = new SmartHomeFacade();

        // Without facade, user would need to control each device individually
        // With facade, they just call one simple method

        smartHome.welcomeMode();
        smartHome.movieMode();
        smartHome.partyMode();
        smartHome.sleepMode();
        smartHome.leaveHomeMode();
    }
}
