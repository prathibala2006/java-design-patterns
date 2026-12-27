package com.patterns.Bridge;

public class Test {
    public static void main(){
        Devices tv = new TV();
        Devices radio = new Radio();

        RemoteControl tvRemote = new RemoteControl(tv);
        RemoteControl radioRemote = new AdvancedRemoteControl(radio);


        tv.turnOn();
        System.out.print("Tv Volume : " +tv.getVolume());
        radio.turnOn();
        radioRemote.volumeUp();
        radioRemote.volumeUp();
        tv.turnOff();
        System.out.println("Tv Volume :" + tv.getVolume());
        System.out.println("radio volume  :" +radio.getVolume());

    }
}

