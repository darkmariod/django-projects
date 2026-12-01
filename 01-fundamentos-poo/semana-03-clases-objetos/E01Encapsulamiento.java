/**
 * Example 01 - Classes, objects, constructors and encapsulation.
 * Run: java 01-fundamentos-poo/semana-03-clases-objetos/E01Encapsulamiento.java
 *
 * A class is the blueprint; an object is the house built from it.
 */
public class E01Encapsulamiento {

    public static void main(String[] args) {
        Person mario = new Person("Mario", 30);
        Person ana = new Person("Ana", 25);

        System.out.println(mario);
        System.out.println(ana);

        mario.setAge(31);
        System.out.println("After birthday: " + mario);

        try {
            ana.setAge(-5); // la validacion del setter protege el estado del objeto
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

/**
 * Atributos privados: nadie fuera de la clase puede modificarlos directamente.
 * Solo se accede a traves de metodos publicos (getters/setters) que validan.
 */
class Person {

    private final String name;
    private int age;

    Person(String name, int age) {
        this.name = name; // "this" distingue el atributo del parametro
        setAge(age);
    }

    String getName() {
        return name;
    }

    int getAge() {
        return age;
    }

    void setAge(int age) {
        if (age < 0) {
            throw new IllegalArgumentException("age cannot be negative");
        }
        this.age = age;
    }

    @Override
    public String toString() {
        return "Person{name='" + name + "', age=" + age + "}";
    }
}
