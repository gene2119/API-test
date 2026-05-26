package org.example.test;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

public class App {
    public static void main(String[] args) {

        List<String> logins = new ArrayList<>();
        logins.add("admin");
        logins.add("HHhjwed");
        logins.add("user");
        logins.add("dima");
        logins.add("kirill");
//
//        getLogins(logins,4);
//        getLogins(logins,6);
//


        //printElementByStartLine(logins,"u");
        printBy(logins,name -> {
            int s = 100;
            if (name.startsWith("u")){
                return true;
            }
            return false;
        });



        printBy(logins,t->t.length() <= 4);

    }

    public static void printBy (List<String> logins, Predicate<String> predicate) {
        for (String login : logins) {
            if (predicate.test(login)) {
                System.out.println(login);
            }
        }
    }


}




