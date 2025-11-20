import  java.util.Scanner;

public class Main {

    public static boolean sleepIn(boolean isWeekday, boolean isVacation) {
        if(!isWeekday || isVacation) {
            return true;
        }
        return false;
    }

    public static int diff21(int number){
        if(number > 21){
            return (number - 21) * 2;
        }
        return 21 - number;
    }

    public static boolean nearHundred(int number){
        if (Math.abs(number) >= 90 && Math.abs(number) <= 110){
            return true;
        } else if (Math.abs(number) >= 190 && Math.abs(number) <= 210){
            return true;
        }
        return false;
    }

    public static String front3(String text){
        if(text.length() > 3){
            text = text.substring(0, 3) + text.substring(0, 3) + text.substring(0, 3); //text.substring(0,3) + text.substring(0,3) + text.substring(0,3);
            return text;
        }

        int num = text.length();
        text = text.substring(0, num) + text.substring(0, num) + text.substring(0, num);
        return text;
    }

    public static void main(String[] args) {
        //System.out.println(sleepIn(false, false));
        //System.out.println(sleepIn(true, false));
        //System.out.println(sleepIn(false, true));

        //System.out.println(diff21(19));

        System.out.println(nearHundred(93));
        System.out.println(nearHundred(90));
        System.out.println(nearHundred(89));

        System.out.println(front3("Java"));
        System.out.println(front3("Ja"));
    }
}