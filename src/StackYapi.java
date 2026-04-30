import java.util.Stack;

public class StackYapi {
    public static void main(String[] args) {
        Stack<String> islemler = new Stack<>();
        islemler.push("Para Yatırma");
        islemler.push("Para Çekme");
        
        System.out.println("Son İşlem: " + islemler.pop());
    }
}