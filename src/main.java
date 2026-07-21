import java.util.ArrayList;
import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        ArrayList<String> myArrList = new ArrayList<>();

        myArrList.add("first string added");
        String var = myArrList.get(1);
        myArrList.add(1,"new string at m");
        System.out.println(myArrList.get(0));

    }
}
