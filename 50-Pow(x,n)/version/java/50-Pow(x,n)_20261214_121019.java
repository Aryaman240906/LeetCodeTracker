// Last updated: 14/12/2026, 12:10:19
1class Solution {
2    public double myPow(double x, int n) {
3        long N = n;
4        if(N<0){
5            return 1.00/power(x,N);
6        }
7        return power(x,N);
8    }
9    private double power(double x , long N){
10        if(N==0){
11            return 1; 
12        }
13        double half = power(x,N/2);
14        if(N%2==0){
15            return half*half;
16        }
17        return half*half*x;
18    }
19}