import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.StringTokenizer;

public class Main {
    static int M,N;
    static int[][] dp;
    static int[][] table;
    static int[] dx = {-1, 1, 0, 0};
    static int[] dy = {0, 0, -1, 1};

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        StringTokenizer st = new StringTokenizer(br.readLine());

        M=Integer.parseInt(st.nextToken());
        N=Integer.parseInt(st.nextToken());

        table=new int[M][N];
        for(int i=0; i<M; i++){
            st=new StringTokenizer(br.readLine());
            for(int j=0; j<N; j++){
                table[i][j]=Integer.parseInt(st.nextToken());
            }
        }

        dp=new int[M][N];

        //-1로 초기화
        for(int i=0; i<M; i++){
            for(int j=0; j<N; j++){
                dp[i][j] = -1;
            }
        }

        bw.write(Integer.toString(cntH(0,0)));
        bw.flush();
        bw.close();
        br.close();
    }

    static int cntH (int x, int y ){
        if(x==M-1 && y==N-1) return 1; //끝점 도달이면 +1
        if(dp[x][y] != -1) return dp[x][y]; //dp 재활용

        dp[x][y]=0;
        for(int i=0; i<4; i++){
            int ex=x+dx[i];
            int ey=y+dy[i];

            if(ex>=M || ex<0 || ey>=N || ey<0) continue;
            if(table[x][y]>table[ex][ey]) {
                dp[x][y]+=cntH(ex,ey);
            }
        }
        return dp[x][y];
    }

}