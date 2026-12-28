
package com.patterns.Bridge;

public class Test {

    public static void main(String[] args) {

        // Testing TV
        System.out.println("===== TV =====");

        Devices tv = new TV();
        AdvancedRemoteControl tvRemote =
                new AdvancedRemoteControl(tv);

        tvRemote.volumeUp(); // TV is OFF
        tvRemote.turnOn();
        tvRemote.volumeUp();
        tvRemote.volumeUp();
        tvRemote.volumeDown();
        tvRemote.mute();
        tvRemote.turnOff();

        // Testing Radio
        System.out.println("\n===== RADIO =====");

        Devices radio = new Radio();
        AdvancedRemoteControl radioRemote =
                new AdvancedRemoteControl(radio);

        radioRemote.turnOn();
        radioRemote.volumeUp();
        radioRemote.volumeUp();
        radioRemote.mute();
        radioRemote.turnOff();

        // Testing SmartSpeaker
        System.out.println("\n===== SMART SPEAKER =====");

        Devices speaker = new SmartSpeaker();
        AdvancedRemoteControl speakerRemote =
                new AdvancedRemoteControl(speaker);

        speakerRemote.turnOn();
        speakerRemote.volumeUp();
        speakerRemote.volumeUp();
        speakerRemote.volumeDown();
        speakerRemote.mute();
        speakerRemote.turnOff();
    }
}

// output :


/*
===== TV =====
Tv is Off . Cannot change volume :
 TV IS ON :
Tv volume :1
Tv volume :2
Tv volume :2
Tv volume :0
TV IS OF :

===== RADIO =====
 Radio  IS ON :
Tv volume : 1
Tv volume : 2
Tv volume : 0
 Radio  IS ON :

===== SMART SPEAKER =====
Speaker is On
volume : 1
volume : 2
volume : 2
volume : 0
Speaker is Off :

 */