package Lab8;

class Time {
    int hour;
    int minute;
    int second;

    Time(int hour, int minute, int second) {
        this.hour = hour;
        this.minute = minute;
        this.second = second;
    }

    //constructor overloading
    Time() {
        this.hour = 0;
        this.minute = 0;
        this.second = 0;
    }

    //method to add two time objects
    public static Time addTime(Time t1, Time t2) {
        Time result = new Time();
        result.second = t1.second + t2.second;
        result.minute = t1.minute + t2.minute + result.second / 60;
        result.hour = t1.hour + t2.hour + result.minute / 60;

        result.second = result.second % 60;
        result.minute = result.minute % 60;
        result.hour = result.hour % 24;

        return result;
    }
    
}

public class TimeCalcu {
    public static void main(String[] args) {
        Time t1 = new Time(02, 55, 55);
        Time t2 = new Time(03, 07, 10);
        Time t3 = new Time(0, 0, 0);

        t3 = Time.addTime(t1, t2);

        System.out.println("Time 1:- " + t1.hour+"h " + t1.minute + "m " + t1.second+"s ");
        System.out.println("Time 2:- " + t2.hour + "h " + t2.minute + "m " + t2.second+"s ");
        System.out.println("Sum of Time :- " + t3.hour + "h " + t3.minute + "m " + t3.second+"s ");

       }
}
