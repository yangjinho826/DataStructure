package Dingcorithm.week1;

public class FindMaxOccurredAlphabet {
    // 가장 많이 등장한 알파벳을 반환하는 함수
    public static char findMaxOccurredAlphabet(String str) {
        int[] freq = new int[26];
        int maxInedx = 0;
        char masOccurred = 'a';

        for (int i = 0; i < str.length(); i++) {
            if(Character.isLetter(str.charAt(i))){
                // 내부적으로 99라는 숫자
                // 99(c) - 97(a) = 2
                freq[str.charAt(i) - 'a']++;
            }
        }

        for (int i = 0; i < 26; i++) {
            if(freq[i] > maxInedx){
                maxInedx = freq[i];
                masOccurred = (char)(i + 'a');
            }
        }

        return masOccurred;
    }


    public static void main(String[] args) {
        System.out.println("정답 = i 현재 풀이 값 = " + findMaxOccurredAlphabet("hello my name is dingcodingco"));
        System.out.println("정답 = e 현재 풀이 값 = " + findMaxOccurredAlphabet("we love algorithm"));
        System.out.println("정답 = b 현재 풀이 값 = " + findMaxOccurredAlphabet("best of best youtube"));
    }
}
