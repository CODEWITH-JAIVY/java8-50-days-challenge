package Day2;

import java.util.function.Function;

public class SrtingLength {
    ///  	Use Function<String, Integer> to get length of a string

    public static void main(String[] args) {
        String st  =  "SAnjeet kumar  " ;
        System.out.println( "Length without lambda function  " + st.length());

        Function<String , Integer > getLength = (s)->{
            return s.length() ;

        } ;
        // lambda referance method
        Function<String , Integer > getLength1 = String::length;

        System.out.println("Using lembda ex  "  +  getLength.apply("SAnjeet kumar roy "));
        System.out.println("Using method reference " + getLength1.apply("Jaivy ROy "));
    }




}