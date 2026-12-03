# LeetCode 739 - Daily Temperatures (Medium)
class Solution:
    def dailyTemperatures(self, temperatures):
        n = len(temperatures)
        answer = [0] * n  # zeros mean "no warmer day ever comes"
        # stack of indices still waiting for warmth; temperatures on the
        # stack always decrease from bottom to top (the monotonic stack)
        waiting = []
        for today in range(n):
            # today is warmer than the day on top: that day's wait is over
            while waiting and temperatures[waiting[-1]] < temperatures[today]:
                day = waiting.pop()
                answer[day] = today - day
            # today waits its turn
            waiting.append(today)
        return answer
