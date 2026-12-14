# Assignment 1 — COSC 214 Fall 2026
Name: David Oni

## Question 1
Counting each initialization, condition, update, and body statement as one second:
- (a) Two independent loops: each costs 1+(n+1)+n+n=3n+2. T(n)=6n+4, O(n).
- (b) Assuming arr[i] is corrected to numbers[i], declarations 3, initialization 1, condition n+1, increments n, if comparisons n, found print 1, unconditional not-found print 1. T(n)=3n+7=22 for n=5, O(n) for a generalized array. As printed, the snippet has an undefined arr variable and does not compile. The not-found print is unconditional.
- (c) Let m=floor(log2(n)) for n>=1. Initialization 1, conditions m+1, updates m, prints m. T(n)=3m+2, O(log n).
- (d) Four nested loops: initializations 1+n+n^2+n^3; conditions (n+1)(1+n+n^2+n^3); increments n+n^2+n^3+n^4; prints n^4. T(n)=3n^4+4n^3+4n^2+4n+2, O(n^4).
- (e) Inner body executes S=n(n+1)/2 times. Outer initialization 1, condition n+1, increment n; inner initialization n, condition S+n, increment S, print S. T(n)=3S+4n+2=(3n^2+11n+4)/2, O(n^2).

## Question 2 — Expected output
```
s1 == s2 : false
s1 == s3 : true

str1 == str2 : true
str1 == str3 : false

str1.equals(str2) : true
str1.equals(str3) : true

str3 == str4 : true

8
C
Comp
COMPUTER

Hello
Hello World
```
The two Student objects are distinct, while s3 aliases s1. String literals share interned references; new String creates a distinct object. String equals compares content. str4 aliases str3. String operations return results without changing the original immutable string; reassignment stores the concatenated result.

These are calculated outputs, not execution logs.
