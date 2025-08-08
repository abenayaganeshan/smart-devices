 class Thermostat extends SmartDevices {
    public Thermostat(String deviceName) {
        super(deviceName);
        //TODO Auto-generated constructor stub
    }
    private double temperature;
   
    public double getThermostat(){
        return temperature;
    }
    public void setThermostat(double temperature){
        this.temperature=temperature;
    }
    @Override
    public void performFunction(){
        System.out.println("The temperature in " + getDeviceName()+" is set to "+ temperature);
    }
    
}
