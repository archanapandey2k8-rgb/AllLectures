class StringTest {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder("First ");
        sb.append(45);
        sb.append(" Now the correct value is ");
        sb.append(45.65);
        System.out.println(sb);
        System.out.println(sb.toString()); // both the answer is same
    }
}
