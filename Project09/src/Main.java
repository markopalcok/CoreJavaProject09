public class Main {
    public static void main(String[] args){
        Student student = new Student("Mirko", 20);
        System.out.print(student.getName() + " ");
        System.out.print(student.getAge()+ " ");
        System.out.println(student.getMoney());

//        Animal cat = new Animal("Mirko");
//        cat.animalTalk();

        Dog dog = new Dog("Duro");
        dog.animalTalk();

    }
}
