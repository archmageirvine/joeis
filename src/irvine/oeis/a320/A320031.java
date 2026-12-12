package irvine.oeis.a320;

import irvine.oeis.triangle.ExponentialSeriesArray;

/**
 * A320031 Square array A(n,k), n &gt;= 0, k &gt;= 0, read by antidiagonals, where column k is the expansion of the e.g.f. exp(x)/(1 - k*x).
 * @author Gregory Morse
 */
public class A320031 extends ExponentialSeriesArray {

  /** Construct the sequence. */
  public A320031() {
    super(0, 0, 0, "exp(x)/(1-K*x)");
  }
}
