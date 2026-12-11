package irvine.oeis.a341;

import irvine.oeis.triangle.ExponentialSeriesArray;

/**
 * A341033 Square array T(n,k), n &gt;= 0, k &gt;= 0, read by antidiagonals, where column k is the expansion of e.g.f. exp(x/(1-k*x)).
 * @author Gregory Morse
 */
public class A341033 extends ExponentialSeriesArray {

  /** Construct the sequence. */
  public A341033() {
    super(0, 0, 0, "exp(x/(1-K*x))");
  }
}
