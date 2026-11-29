import java.util.*;
class EquilibriumIndex {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        boolean f = false;
        int[] arr = new int[n];
        int[] p = new int[n];
        for(int i = 0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        p[0] = arr[0];
        for(int i = 1;i<n;i++){
            p[i] = p[i-1]+arr[i];
        }
        for(int i = 1;i<n;i++){
            if(p[i-1]==(p[n-1]-p[i])){
                System.out.println(i);
                f=true;
                break ;
            }      
        }
        if(!f){
            System.out.println(-1);
        }
    }
}
