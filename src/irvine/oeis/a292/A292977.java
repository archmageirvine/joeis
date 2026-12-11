package irvine.oeis.a292;

import irvine.oeis.triangle.ExponentialSeriesArray;

/**
 * A292977 Square array A(n,k), n &gt;= 0, k &gt;= 0, read by antidiagonals, where column k is the expansion of e.g.f. exp(-k*x)/(1 - x).
 * @author Gregory Morse
 */
public class A292977 extends ExponentialSeriesArray {

  /** Construct the sequence. */
  public A292977() {
    super(0, 0, 0, "exp(-K*x)/(1-x)");
  }
}
