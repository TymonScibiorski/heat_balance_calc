public class Body {
    Integer massKg;
    Integer temperatureC;
    int temperatureK;

    public Body(int mass, int temperatureC) {
        this.massKg = mass;
        this.temperatureC = temperatureC;
        setTemperatureK(temperatureC);
    }

    public void setTemperatureK(int temperatureC) {
        this.temperatureK = temperatureC+273;
    }

    @Override
    public String toString() {
        return "Body{" +
                "mass=" + massKg +
                ", temperatureC=" + temperatureC +
                ", temperatureK=" + temperatureK +
                '}';
    }
}
