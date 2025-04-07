import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt(); //정수값
        int K = sc.nextInt(); //지워질K번째의 값
        System.out.println(findDeleteNum(N,K));
    }
    
    public static int findDeleteNum(int N, int K){
        boolean[] isDeleted = new boolean[N+1]; //0부터 N까지 지워졌는지
        int count=0; //지워진 숫자의 개수
        int result=0; //K번째 지워진 수
        
        for (int i=2; i<=N;i++){ 
            if(!isDeleted[i]){//i가 소수라면
                for (int j=i;j<=N;j+=i){//i의 배수를 지움
                    if(!isDeleted[j]){
                        isDeleted[j]=true;
                        count++;
                        if(count==K){
                            result=j;
                            return result;
                        }
                    }
                }
            }
        }
        return result;
    }
}