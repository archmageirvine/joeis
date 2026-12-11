package irvine.oeis.a293;

import irvine.oeis.triangle.ExponentialSeriesArray;

/**
 * A293012 Square array A(n,k), n &gt;= 0, k &gt;= 0, read by antidiagonals, where column k is the expansion of e.g.f. exp(x/(1 - x)^k).
 * @author Gregory Morse
 */
public class A293012 extends ExponentialSeriesArray {

  /** Construct the sequence. */
  public A293012() {
    super(0, 0, 0, "exp(x/(1-x)^K)");
  }
}
