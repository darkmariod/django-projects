/**
 * Example 01 - Variables, primitive types and basic operators.
 * Run: java 01-fundamentos-poo/semana-01-bases/E01Variables.java
 */
public class E01Variables {

    public static void main(String[] args) {
        // Tipos primitivos: guardan el valor directamente
        int age = 30;
        double height = 1.75;
        boolean isStudent = true;
        char initial = 'M';

        // String es una clase (tipo de referencia), no un primitivo
        String name = "Mario";

        System.out.println("Name: " + name + " (" + initial + ")");
        System.out.println("Age: " + age);
        System.out.println("Height: " + height);
        System.out.println("Student: " + isStudent);

        // Operadores aritmeticos: ojo con la division entera
        int a = 7;
        int b = 2;
        System.out.println("7 / 2 (int)    = " + (a / b));          // 3
        System.out.println("7 / 2 (double) = " + ((double) a / b)); // 3.5
        System.out.println("7 % 2 (resto)  = " + (a % b));          // 1

        // Condicional simple
        if (age >= 18) {
            System.out.println(name + " is an adult");
        } else {
            System.out.println(name + " is a minor");
        }
    }
}
