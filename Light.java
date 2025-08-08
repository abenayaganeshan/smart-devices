class Light extends SmartDevices{
    public Light(String deviceName) {
        super(deviceName);
    }
    private int brightnesslevel;
    public void setBrightness(int level){
        this.brightnesslevel=level;
    }
    @Override
    void performFunction() {
        System.out.println("The brightness level "+ getDeviceName()+" is set to : "+brightnesslevel);
    }
}
