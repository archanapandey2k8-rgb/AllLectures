class StringFormat {
    public static void main(String[] args) {
        String name = "Aaku";
        int marks = 45890;
        System.out.println("Hello " + name +" Your marks are : " + marks);
           System.out.printf("Hello %s your marks are %d", name, marks );// using printf
        System.out.println();
        System.out.printf("Hello %S your marks are %d", name, marks); // make name capital(%S)
        System.out.println();
        System.out.printf("Hello %s your marks are %5d", name, marks);
        System.out.println();
        System.out.printf("Hello %s your marks are %,5d", name, marks);
        System.out.println();
        System.out.printf("Hello %s your marks are %0,10d", name, marks);
    }
}
