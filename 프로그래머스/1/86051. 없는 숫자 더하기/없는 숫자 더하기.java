class Solution {
    public int solution(int[] numbers) {
        int answer = 0;
        for(int i=0; i<numbers.length; i++){
            answer+=numbers[i];
        }
        int sum = 0;
        sum = 45 - answer;
        return sum;
    }
}