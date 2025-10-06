public class TrimExample {
    public static void main(String[] args) {
        String str = "   Hello World   ";
        System.out.println("Before trim: \"" + str + "\"");
        
        String trimmedStr = str.trim();
        System.out.println("After trim: \"" + trimmedStr + "\"");
    }
}

