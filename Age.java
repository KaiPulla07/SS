
class AgeException extends Exception {
    AgeException(String s) {
        super(s);
    }
}

class Age {
    public static void main(String[] args) {
        try {
            int age = 15;

            if (age < 18)
                throw new AgeException("Not Eligible");
        }
        catch (AgeException e) {
            System.out.println(e.getMessage());
        }
    }
}
