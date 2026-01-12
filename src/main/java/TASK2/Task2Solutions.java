package TASK2;

enum LightColor {
    RED,
    YELLOW,
    GREEN
}

class TrafficLightSimulator {

    private LightColor currentLight;

    public TrafficLightSimulator(LightColor startColor) {
        this.currentLight = startColor;
    }

    public void changeColor() {
        switch (currentLight) {
            case RED:
                currentLight = LightColor.GREEN;
                break;
            case GREEN:
                currentLight = LightColor.YELLOW;
                break;
            case YELLOW:
                currentLight = LightColor.RED;
                break;
        }
    }

    @Override
    public String toString() {
        return "The traffic light is currently: " + currentLight;
    }
}

public class Task2Solutions {
    public static void main(String[] args) {
        TrafficLightSimulator simulator = new TrafficLightSimulator(LightColor.RED);

        System.out.println("--- Starting Traffic Light Simulation ---");

        for (int i = 0; i < 10; i++) {
            System.out.println(simulator.toString());
            simulator.changeColor();
        }
    }
}
