class Animal {
    Animal reproduce() {
        System.out.println("Animal reproducing");
        return new Animal();
    }

    void eat() {
        System.out.println("Animal eating generic food");
    }

    void eat(String food) {
        System.out.println("Animal eating " + food);
    }
}

class Dog extends Animal {
    @Override
    Dog reproduce() {
        System.out.println("Dog reproducing");
        return new Dog();
    }
}

public class Problem07 {
    public static void main(String[] args) {
        Animal a = new Dog();
        Animal offspring1 = a.reproduce();

        Dog d = new Dog();
        Dog offspring2 = d.reproduce();

        d.eat();
        d.eat("bones");
    }
}
