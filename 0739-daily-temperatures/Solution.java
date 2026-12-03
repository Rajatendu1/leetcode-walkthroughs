// LeetCode 739 - Daily Temperatures (Medium)
import java.util.ArrayDeque;
import java.util.Deque;

class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int n = temperatures.length;
        int[] answer = new int[n]; // zeros mean "no warmer day ever comes"
        // stack of indices still waiting for warmth; their temperatures
        // always decrease from bottom to top (the monotonic stack)
        Deque<Integer> waiting = new ArrayDeque<>();
        for (int today = 0; today < n; today++) {
            // today is warmer than the day on top: that day's wait is over
            while (!waiting.isEmpty() && temperatures[waiting.peek()] < temperatures[today]) {
                int day = waiting.pop();
                answer[day] = today - day;
            }
            // today waits its turn
            waiting.push(today);
        }
        return answer;
    }
}
