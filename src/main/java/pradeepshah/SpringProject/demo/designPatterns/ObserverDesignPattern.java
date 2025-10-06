package pradeepshah.SpringProject.demo.designPatterns;

import java.util.ArrayList;
import java.util.List;

/**
 * client -> observable(interface) -> observer(interface) -> observer concrete class
 * observable apis  -> addObserver(), removeObserver(), notify(), setData()
 * observer apis -> consume()
 *
 * applications:
 * Weather Applications:
 * Social Media Feeds: When we follow someone on Instagram, Facebook, or Twitter, we become observer of their
 * profile. When they post new content, we are automatically notified.
 * Subscription Services: YouTube subscriptions
 * Stock Market Trackers: When the price of a stock (or state) changes, the stock's market system (the observable)
 * sends out notifications to all interested investors (the observers).
 */
public class ObserverDesignPattern {

    public interface WeatherObservable{
        void addObserver(WeatherObserver weatherObserver);
        void removeObserver(WeatherObserver weatherObserver);
        void notifyObserver();
        void setWeatherSettings(float temperature, float humidity, float pressure);

    }
    public static class WeatherStation implements WeatherObservable{

        private final List<WeatherObserver> weatherObserverList;

        private float temperature;
        private float humidity;
        private float pressure;

        public WeatherStation(){
            weatherObserverList = new ArrayList<>();
        }
        @Override
        public void addObserver(WeatherObserver weatherObserver) {
            weatherObserverList.add(weatherObserver);
        }

        @Override
        public void setWeatherSettings(float temperature, float humidity, float pressure) {
            this.temperature  = temperature;
            this.humidity = humidity;
            this.pressure = pressure;
            notifyObserver();
        }

        @Override
        public void notifyObserver() {
            for(WeatherObserver weatherObserver : weatherObserverList){
                weatherObserver.updateObserver(temperature, humidity,pressure);
            }
        }

        @Override
        public void removeObserver(WeatherObserver weatherObserver) {
            for(WeatherObserver observer : weatherObserverList){
                if(observer.equals(weatherObserver)){
                    weatherObserverList.remove(observer);
                    break;
                }
            }
            System.out.println("successfully removed the observer: " + weatherObserver.getClass().getSimpleName());
        }
    }


    interface WeatherObserver{
         void updateObserver(float temperature, float humidity, float pressure);
    }

    public static class  WeatherForecastDisplay implements WeatherObserver{
        @Override
         public void updateObserver(float temperature, float humidity, float pressure){
            System.out.println("------Latest Weather Forecasting Report-----\n"  +  "Temperature: " + temperature + "\n" + "Humidity: " + humidity + "\n" + "Pressure: " + pressure);
        }

    }

    public static class CurrentConditionDisplay implements WeatherObserver{
        @Override
        public void updateObserver(float temperature, float humidity, float pressure){
            System.out.println("------Latest Current condition display-----\n"  +  "Temperature: " + temperature + "\n" + "Humidity: " + humidity + "\n" + "Pressure: " + pressure);
        }
    }

    public static void main(String[] args){
        WeatherStation weatherStation = new WeatherStation();

        WeatherForecastDisplay weatherForecastDisplay = new WeatherForecastDisplay();
        CurrentConditionDisplay currentConditionDisplay = new CurrentConditionDisplay();
        weatherStation.addObserver(weatherForecastDisplay);
        weatherStation.addObserver(currentConditionDisplay);
        weatherStation.setWeatherSettings(30.99f,89.00f, 34.00f);
        weatherStation.removeObserver(weatherForecastDisplay);
        weatherStation.setWeatherSettings(31.99f,89.00f, 34.00f);
    }


}
