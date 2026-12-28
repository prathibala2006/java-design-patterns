package com.patterns.Bridge;

public class TV implements Devices {
    private int volume =0;
    private boolean isOn ;


    @Override
    public void turnOn() {
        isOn = true;
        System.out.println(" TV IS ON : ");

    }

    @Override
    public void turnOff() {
        isOn = false;
        System.out.println("TV IS OF : ");
    }

    @Override
    public void setVolume(int volume) {
        if(isOn ) {
            if(volume > 100 )
                volume = 100;
            else if(volume < 0)
                volume =0 ;

            this.volume = volume;
            System.out.println("Tv volume :" + volume);
        }
        else {
            System.out.println("Tv is Off . Cannot change volume :");
        }
    }

    @Override
    public int getVolume() {
        return volume;
    }
}
