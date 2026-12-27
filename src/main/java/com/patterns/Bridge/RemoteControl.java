package com.patterns.Bridge;

public class RemoteControl {

    protected Devices devices ;

    RemoteControl(Devices devices) {
        this.devices = devices;
    }

    public void turnOff(){
        devices.turnOff();
    }

    public void turnOn(){
        devices.turnOn();
    }

    public void  volumeUp(){
        int currentVolume = devices.getVolume();
         devices.setVolume(currentVolume+1);
    }


}
