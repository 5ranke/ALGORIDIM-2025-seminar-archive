import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws Exception {
        // [2053 숫자야구]
        // 후보 가능한 수를 먼저 추리고 -> boolean[1000] 123~999
        // 입력받은 수와 가능한 수를 각 위치 별로 문자 비교하여
        // strike, ball 카운트하고, 정답 개수 카운트

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());

        boolean[] check = new boolean[1000];

        //일단 후보 가능한 수 체크(숫자 다 다른 수)
        for (int a=1; a<10; a++)
            for (int b=1; b<10; b++)
                for (int c=1; c<10; c++)
                    if(a!=b && b!=c && c!=a) check[a*100+b*10+c]=true;

        for (int i=0; i<N; i++) {
            st=new StringTokenizer(br.readLine());//이거 안써주면 에러남 왜지..?
            int exNum = Integer.parseInt(st.nextToken());
            int exStrike = Integer.parseInt(st.nextToken());
            int exBall = Integer.parseInt(st.nextToken());

            //완전탐색
            for(int num = 123; num<1000; num++){
                if(check[num]){ //만약 후보 가능성이 있는 수라면
                    int strike=0, ball=0; //스트라이크, 볼 초기화
                    for(int a=0;a<3;a++){ //exNum의 자리수 별 char 저장
                        char aChar=Integer.toString(exNum).charAt(a);
                        for(int b=0;b<3;b++){ //num의 자리수 별 char 저장
                            char bChar=Integer.toString(num).charAt(b);

                            if(aChar==bChar && a==b) strike++; //char도 같고 index도 같으면 strike
                            else if(aChar==bChar && a!=b) ball++; //char는 같은데 index가 다르면 ball
                        }
                    }
                    //스트라이크나 볼이 하나라도 다르면 후보 불가능임
                    if(strike!=exStrike || ball!=exBall) check[num]=false;
                }
            }
        }

        int count=0;
        for(int num=123; num<1000; num++) if(check[num]) count++;
        System.out.print(count); //후보 가능한 수 개수 세기
    }
}