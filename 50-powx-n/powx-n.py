import math


class Solution(object):

    def myPow(self, x, n):
        """
        :type x: float
        :type n: int
        :rtype: float
        """
        if n == 0 or x == 1.0:
            return 1.0
        if x == 0.0:
            return 0.0 if n > 0 else float("inf")
        if x == -1.0:
            return 1.0 if n % 2 == 0 else -1.0

        sign = -1.0 if (x < 0 and n % 2 != 0) else 1.0
        return sign * math.exp(n * math.log(abs(x)))