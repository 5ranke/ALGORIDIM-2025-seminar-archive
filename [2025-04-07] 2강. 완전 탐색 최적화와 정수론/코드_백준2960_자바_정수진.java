import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int K = Integer.parseInt(st.nextToken());

        boolean[] nList = new boolean[N+1];//안지워진 애들 false
        int cnt=0; //몇 번째인지 체킹

        for(int i=2; i<=N; i++) {
            if (!nList[i]) {
                for (int j = i; j <= N; j += i) {
                    if (!nList[j]) {
                        nList[j] = true; //소수 지우기
                        cnt++;
                        if (cnt == K) {
                            System.out.print(j);
                            return;
                        }
                    }
                }
            }
        }
    }
}