package irvine.oeis.a292;

import irvine.oeis.triangle.ExponentialSeriesArray;

/**
 * A292913 Square array A(n,k), n &gt;= 0, k &gt;= 0, read by antidiagonals, where column k is the expansion of e.g.f. exp(exp(k*x)-1).
 * @author Gregory Morse
 */
public class A292913 extends ExponentialSeriesArray {

  /** Construct the sequence. */
  public A292913() {
    super(0, 0, 0, "exp(exp(K*x)-1)");
  }
}
