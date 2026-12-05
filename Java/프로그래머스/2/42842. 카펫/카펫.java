class Solution {
    public int[] solution(int brown, int yellow) {
        int total = brown + yellow;

        for (int h = 3; h <= total; h++) {
            if (total % h != 0) continue;   // 나누어떨어져야 직사각형이 됨

            int w = total / h;
            if (w < h) break;               // 가로 ≥ 세로 조건

            if ((w - 2) * (h - 2) == yellow) {
                return new int[]{w, h};
            }
        }
        return new int[0];   // 문제 조건상 여기까지 오지 않음
    }
}