package irvine.oeis.a293;

import irvine.oeis.triangle.ExponentialSeriesArray;

/**
 * A293133 Square array A(n,k), n &gt;= 0, k &gt;= 0, read by antidiagonals, where column k is the expansion of e.g.f. exp(x^(k+1)/(1+x)).
 * @author Gregory Morse
 */
public class A293133 extends ExponentialSeriesArray {

  /** Construct the sequence. */
  public A293133() {
    super(0, 0, 0, "exp(x^(K+1)/(1+x))");
  }
}
