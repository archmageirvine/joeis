package irvine.oeis.a334;

import irvine.oeis.triangle.ExponentialSeriesArray;

/**
 * A334369 Square array T(n,k), n &gt;= 0, k &gt;= 0, read by antidiagonals, where column k is the expansion of e.g.f. (1 - (k-1)*log(1 + x))/(1 - k*log(1 + x)).
 * @author Gregory Morse
 */
public class A334369 extends ExponentialSeriesArray {

  /** Construct the sequence. */
  public A334369() {
    super(0, 0, 0, "(1-(K-1)*log(1+x))/(1-K*log(1+x))");
  }
}
