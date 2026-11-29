// U3.6
class U3_6 {
    static void show() throws Exception {
        throw new Exception("Exception from show method");
    }
    public static void main(String[] args) {
        try {
            show();
        } catch (Exception e) {
            System.out.println("Caught: " + e.getMessage());
        }
    }
}
 
