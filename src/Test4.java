class Bicycle2  {      int gear2;
    int speed2;
    public Bicycle2(int gear, int speed) {
        this.gear2 = gear;
        this.speed2 = speed;
    }
    public void applyBrake2(int n) {
        speed2 -= n;
    }
    public void speedUp2(int n) {
        speed2 += n;
    }
    public String toString2()  {
        return("No of gears are "+gear2  + " , speed of bicycle is "+speed2);
    }
}
class MountainBike2 extends Bicycle2  {
    int seatHeight2;
    public MountainBike2(int gear,int speed,  int startHeight) {
        super(gear, speed);
        seatHeight2 = startHeight;
    }
    public void setHeight2(int h) {
        seatHeight2 = h;
    }
    public String toString2() {
        return (super.toString2()+ ", seat height is "+ seatHeight2);
    }
}
public class Test4  {
    public static void main(String args[])  {
        MountainBike2 mb = new MountainBike2(4, 70, 15);
        mb.speedUp2(5);
        mb.setHeight2(10);
        mb.applyBrake2(20);
        System.out.println(mb.toString2());
    }
}



