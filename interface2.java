//     interface with default methods

interface gps{
    void gpsOn();
    void gpsOf();
}
interface mediaPlayer{
    void mediaPlayerOn();
    default void mediaPlayerPause(){
        System.out.println("mediaplayer is paused");
    };
    void mediaPlayerOf();
}

class cellPhone{
    public String pickCall(String num){
        System.out.println("number is " + num);
        return num;
    }
    public void answer(){
        System.out.println("number is connecting.....");
    }
    public void endCall(){
        System.out.println("call ended");
    }
}
class smartPhone extends cellPhone implements gps, mediaPlayer {
    public void gpsOn(){
        System.out.println("GPS is on");
    }
    public void gpsOf(){
        System.out.println("GPS is of");
    }

    public void mediaPlayerOn(){
        System.out.println("media player is on");
    };
    public void mediaPlayerOf(){
        System.out.println("media player is of");
    };
} 

public class interface2 {
    public static void main(String[] args) {
        smartPhone s = new smartPhone();
        s.mediaPlayerOn();
        s.mediaPlayerOf();
        s.pickCall("9054142262");
        s.answer();
        s.endCall();
    }
}
