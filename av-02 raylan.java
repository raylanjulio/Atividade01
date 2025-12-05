import java.util.*;
import java.lang.*;
import java.io.*;

 class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double celsius = scanner.nextDouble();
        double fahrenheit = (celsius * 9/5)+32;
        double kelvin = (celsius) + 273.15;

      System.out.println("Temperatura em celsius: " + celsius + " °C");
      System.out.println("Temperatura em Fahrenheit: " + fahrenheit + " °F");
      System.out.println("Temperatura em Kelvin: " + kelvin + " K");
    }
 }