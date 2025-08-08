 class Room {
    private String roomName;
    private SmartDevices device1;
    private SmartDevices device2;
    public Room(String roomName,SmartDevices device1,SmartDevices device2){
        this.roomName=roomName;
        this.device1=device1;
        this.device2=device2;
    }
    public void showRoomDevices(){
        System.out.println("Room name : "+ roomName );
        System.out.println("device 1 : "+ device1.getDeviceName());
        System.out.println("device 2 : "+ device2.getDeviceName());

    }
    public void controlDevices(){
        device1.performFunction();
        device2.performFunction();
    }
}
