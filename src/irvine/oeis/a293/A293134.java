package irvine.oeis.a293;

import irvine.oeis.triangle.ExponentialSeriesArray;

/**
 * A293134 Square array A(n,k), n &gt;= 0, k &gt;= 0, read by antidiagonals, where column k is the expansion of e.g.f. exp(-x^(k+1)/(1+x)).
 * @author Gregory Morse
 */
public class A293134 extends ExponentialSeriesArray {

  /** Construct the sequence. */
  public A293134() {
    super(0, 0, 0, "exp(-x^(K+1)/(1+x))");
  }
}
