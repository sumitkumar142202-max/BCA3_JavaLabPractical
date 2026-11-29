// U3.4
class U3_4 {
    public static void main(String[] args) {
        try {
            String s = null;
            int a[] = new int[3];
            a[4] = 5;
            System.out.println(s.length());
        } catch (ArithmeticException e) {
            System.out.println("Arithmetic Exception");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Array Index Out Of Bounds Exception");
        } catch (NullPointerException e) {
            System.out.println("Null Pointer Exception");
        } catch (Exception e) {
            System.out.println("Some other exception");
        }
    }
}
