import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class 자바_정수진 {
    static int cnt=0;
    public static void main(String[] args) throws Exception {
        //공약수열 #14252
        //약수가 1이 아닐 때 최대로 들어가는 수가 2개라는데
        //왜인지 모르겠음...

        //GPT 답변 : 이론적으로, "임의의 두 자연수 a, b가 있을 때,
        //그 사이에 GCD 가 1인 인접쌍을 갖는 수열을 만들기 위해서는
        //최대 2개의 수를 추가하면 충분하다"는 수론적 사실이 있기 때문입니다.

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(br.readLine());

        StringTokenizer st = new StringTokenizer(br.readLine());

        //정렬하기 위해 숫자 리스트로 저장
        int[] num = new int[N];
        for(int i=0; i<N; i++)
            num[i]=Integer.parseInt(st.nextToken());

        //오름차순 정렬
        Arrays.sort(num);

        for(int i=0; i<N-1; i++){
            //두 수의 약수가 1을 넘으면 함수 실행
            if(gcd(num[i], num[i+1])>1)
                addNum(num[i],num[i+1]);
        }
        System.out.print(cnt);

    }

    static int gcd(int a,int b){
        if(b==0) return a;
        return gcd(b,a%b);

    }

    static void addNum(int a, int b){
        for(int tmp=a+1; tmp<b; tmp++){
            if(gcd(a,tmp)+gcd(tmp,b)==2){
                //만약 약수가 1인 수 찾으면 cnt+1
                cnt++;
                return;
            }
            if(tmp == b-1)
                //못 찾았다면 cnt+2
                cnt+=2;
        }
    }
}