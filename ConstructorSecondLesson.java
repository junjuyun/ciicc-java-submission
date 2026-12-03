public class ConstructorSecondLesson {
    public static void main(String[] args) {
        int numEggs = 0;
        
    }
}

class Swan {

}

class Name {
    String first = "Marc";
    String last = "Yim";
    String full = first + last;
    public static void main(String[] args) {
        Name name1 = new Name();
        System.out.println(name1.full);
        name1.first = "Anton";
        name1.last = "Racal";
        System.out.println(name1.full);
    }
}

