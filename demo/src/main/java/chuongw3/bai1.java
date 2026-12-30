package chuongw3;

public class bai1 {

    static class Animal {
        public void amThanh() {
            System.out.println("Tieng dong vat");
        }
    }

    static class Cat extends Animal {
        @Override
        public void amThanh() {
            System.out.println("Meo meo meo");
        }
    }

    public static void main(String[] args) {
        Animal animal = new Animal();
        Cat cat = new Cat();

        animal.amThanh();
        cat.amThanh();
    }
}
