import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int H = Integer.parseInt(st.nextToken());
        int W = Integer.parseInt(st.nextToken());


        st = new StringTokenizer(br.readLine());
        int[] block = new int[W];
        for(int i=0; i<W; i++){
            block[i]=Integer.parseInt(st.nextToken());
        }

        int[] left = new int[W];
        int[] right = new int[W];

        left[0] = block[0];
        for(int i=1; i<W; i++){
            left[i]=Math.max(left[i-1],block[i]);
        }

        right[W-1]=block[W-1];
        for(int i=W-2; i>=0; i--){
            right[i]=Math.max(right[i+1],block[i]);
        }

        int water=0;

        for(int i=0; i<W; i++){
            water+=Math.min(left[i],right[i])-block[i];
            //기둥을 만나면 값이 아예 커져버리므로
            //커진 부분 제외하려면 왼쪽기준, 오른쪽 기준 겹쳐서
            //작은 게 정답임. 거기서 아랫바닥 빼면됨.
        }

        bw.write(Integer.toString(water));
        bw.close();
    }
}