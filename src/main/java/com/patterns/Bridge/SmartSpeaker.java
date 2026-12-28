package com.patterns.Bridge;

public class SmartSpeaker implements Devices{
   private  int volume =0 ;

   private boolean isOn = false;
    @Override
    public void turnOn() {
        isOn = true;
        System.out.println("Speaker is On");
    }

    @Override
    public void turnOff() {
        isOn = false;
        System.out.println("Speaker is Off :");
    }

    @Override
    public void setVolume(int volume) {
        if(isOn){
            if(volume > 100)
                volume =100;
            else if(volume < 0)
                volume =0;
            this.volume = volume;
            System.out.println("volume : " +volume );
        }
        else {
            System.out.println("Speaker is Off : ");
        }

    }

    @Override
    public int getVolume() {
        return volume ;
    }
}
