package irvine.oeis.a157;

import irvine.oeis.triangle.EulerianThreeTerm;

/**
 * A157181 A new general triangle sequence based on the Eulerian form in three parts ( subtraction):m=3; t0(n,k)=If[n*k == 0, 1, Sum[(-1)^j Binomial[n + 1, j](k + 1 - j)^n, {j, 0, k + 1}]] t(n,k,m)=If[n == 0, 1, ( m*(n - k) + 1)*t0(n - 1 + 1, k - 1) + (m*k + 1)*t0(n - 1 + 1, k) - m*k*(n - k)*t0(n - 2 + 1, k - 1)].
 * @author Gregory Morse
 */
public class A157181 extends EulerianThreeTerm {

  /** Construct the sequence. */
  public A157181() {
    super(3, false);
  }
}
