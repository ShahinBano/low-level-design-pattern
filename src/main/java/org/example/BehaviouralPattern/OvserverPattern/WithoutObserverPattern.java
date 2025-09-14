package org.example.BehaviouralPattern.OvserverPattern;


class DisplayDevice{
    public void showTemp(float temp){
        System.out.println("Current Temperatiure "+temp+"C");
    }
}
class WeatherStations {
    private float temperature;
    private DisplayDevice displayDevice;
    public WeatherStations(DisplayDevice displayDevice){
        this.displayDevice=displayDevice;
    }

    public void setTemperature(float temp){
        this.temperature=temp;
        notifyDevice();
    }

    private void notifyDevice() {
        displayDevice.showTemp(temperature);
    }
}

public class WithoutObserverPattern {
    public static void main(String[] args) {
        DisplayDevice device = new DisplayDevice();
        WeatherStations station = new WeatherStations(device);
        station.setTemperature(35);
        station.setTemperature(24);

    }

}
