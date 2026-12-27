package irvine.oeis.a157;

/**
 * A157630 A general recursion triangle with third part a power triangle:m=3; Power triangle: f(n,k,m)=If[n*k*(n - k) == 0, 1, n^m - (k^m + (n - k)^m)]; Recursion: A(n,k,m)=(m*(n - k) + 1)*A(n - 1, k - 1, m) + (m*k + 1)*A(n - 1, k, m) + m*f(n, k, m)*A(n - 2, k - 1, m).
 * @author Gregory Morse
 */
public class A157630 extends A157629 {

  /** Construct the sequence. */
  public A157630() {
    super(3);
  }
}
