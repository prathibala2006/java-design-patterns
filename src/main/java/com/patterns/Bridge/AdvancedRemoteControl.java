package com.patterns.Bridge;

public class AdvancedRemoteControl extends RemoteControl{


    AdvancedRemoteControl(Devices devices) {
        super(devices);

    }

    public void mute(){
        devices.setVolume(0);
    }

    public void volumeDown(){
        int volume  = devices.getVolume();
        if(volume >0){
            devices.setVolume(volume--);
        }
    }

}
