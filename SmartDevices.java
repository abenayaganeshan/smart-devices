abstract class SmartDevices {
    private String deviceName;
    public SmartDevices(String deviceName){
        this.deviceName=deviceName;
    }
    public String getDeviceName(){
        return deviceName;
    }
    public void setDeviceName(String deviceName) {
        this.deviceName = deviceName;
    }
    abstract void performFunction();
}
