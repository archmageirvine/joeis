package irvine.oeis.a295;

import irvine.oeis.triangle.ExponentialSeriesArray;

/**
 * A295181 Square array A(n,k), n &gt;= 0, k &gt;= 0, read by antidiagonals, where column k is the expansion of e.g.f. exp(-k*x)/(1 - x)^k.
 * @author Gregory Morse
 */
public class A295181 extends ExponentialSeriesArray {

  /** Construct the sequence. */
  public A295181() {
    super(0, 0, 0, "exp(-K*x)/(1-x)^K");
  }
}
