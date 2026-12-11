package irvine.oeis.a293;

import irvine.oeis.triangle.ExponentialSeriesArray;

/**
 * A293119 Square array A(n,k), n &gt;= 0, k &gt;= 0, read by antidiagonals, where column k is the expansion of e.g.f. Product_{i&gt;k} exp(-x^i).
 * @author Gregory Morse
 */
public class A293119 extends ExponentialSeriesArray {

  /** Construct the sequence. */
  public A293119() {
    super(0, 0, 0, "exp(-x^(K+1)/(1-x))");
  }
}
