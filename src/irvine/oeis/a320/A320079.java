package irvine.oeis.a320;

import irvine.oeis.triangle.ExponentialSeriesArray;

/**
 * A320079 Square array A(n,k), n &gt;= 0, k &gt;= 0, read by antidiagonals, where column k is the expansion of e.g.f. 1/(1 + k*log(1 - x)).
 * @author Gregory Morse
 */
public class A320079 extends ExponentialSeriesArray {

  /** Construct the sequence. */
  public A320079() {
    super(0, 0, 0, "1/(1+K*log(1-x))");
  }
}
