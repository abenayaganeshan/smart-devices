public class Main {
    public static void main(String[] args) {
        Light livingroomlight=new Light("living room light");
        livingroomlight.setBrightness(56);
        Thermostat livingroomthermostat = new Thermostat("living room thermostat");
        livingroomthermostat.setThermostat(87);
        Light bedroomlight=new Light("bedroom light");
        bedroomlight.setBrightness(78);
        Thermostat bedroomthermostat = new Thermostat("bedroom thermostat");
        bedroomthermostat.setThermostat(98);
        Room livingroom= new Room("living room",livingroomlight,livingroomthermostat);
        Room bedroom = new Room("bedroom",bedroomlight,bedroomthermostat);
        House house=new House(livingroom,bedroom);
        house.showAllDevices();
        house.controlAllDevices();
    }
}
