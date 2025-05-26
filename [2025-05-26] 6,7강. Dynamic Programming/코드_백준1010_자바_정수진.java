import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.StringTokenizer;

public class Main {
    static int[][] dp = new int[31][31];

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        StringTokenizer st;

        int T = Integer.parseInt(br.readLine());

        for(int i=0; i<T; i++){
            st=new StringTokenizer(br.readLine());

            int N=Integer.parseInt(st.nextToken());
            int M=Integer.parseInt(st.nextToken());

            bw.write(Integer.toString(combi(M,N))+"\n");
        }

        bw.flush();
        bw.close();
        br.close();
    }

    //조합함수 공식. n개 중 r개 선택하는 경우의 수
    static int combi(int n, int r){
        if(dp[n][r]>0) return dp[n][r];
        if(n==r||r==0) return dp[n][r]=1;
        return dp[n][r]=combi(n-1,r-1)+combi(n-1,r);
    }
}