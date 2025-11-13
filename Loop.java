package basic;
public class Loop {
    public static void main(String[] args) {
        int n = 6;
        for(int i=1; i<=n; i++){
            System.out.println("Hello java "+i);
        }
        int j=1;
        while(j<=n){
            System.out.println("while loop Hello java "+j);
            j++;
        }
    }
}
