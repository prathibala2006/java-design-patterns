package com.patterns.Bridge;

public class Radio implements   Devices{
    private int volume ;
    private boolean isOn;
    @Override
    public void turnOn() {
        isOn = true;
        System.out.println(" Radio  IS ON : ");
    }

    @Override
    public void turnOff() {
        isOn = false;
        System.out.println(" Radio  IS ON :");
    }

    @Override
    public void setVolume(int volume) {
        if(isOn) {
            this.volume = volume;
            System.out.println("Tv volume : " +volume);
        }
        else {
            System.out.println("Tv is off . Cannot change volume : ");
        }
    }

    @Override
    public int getVolume() {
        return volume;
    }
}
