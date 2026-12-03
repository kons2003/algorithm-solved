import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        char[] str = br.readLine().toCharArray();
        char[] bomb = br.readLine().toCharArray();

        char[] result = new char[str.length];
        int index = 0; // result의 현재 인덱스

        for (int i = 0; i < str.length; i++) {
            result[index++] = str[i];

            // result의 문자열 길이가 폭발 문자열 이상이고, 마지막 글자가 같을 때
            if (index >= bomb.length && result[index - 1] == bomb[bomb.length - 1]) {
                boolean isSame = true;
                int startIndex = index - bomb.length;

                // 폭발 문자열과 같은지 검사
                for (int j = 0; j < bomb.length; j++) {
                    if (result[startIndex + j] != bomb[j]) { // 하나라도 다르면 멈춤
                        isSame = false;
                        break;
                    }
                }

                // 일치하면 폭발 문자열 이전 문자로 인덱스 이동(삭제 처리)
                if (isSame) {
                    index -= bomb.length;
                }
            }
        }

        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        if (index == 0) {
            bw.write("FRULA");
        } else {
            bw.write(result, 0, index);
        }
        bw.flush();
    }
}
