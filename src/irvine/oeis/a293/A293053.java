package irvine.oeis.a293;

import irvine.oeis.triangle.ExponentialSeriesArray;

/**
 * A293053 Square array A(n,k), n &gt;= 0, k &gt;= 0, read by antidiagonals, where column k is the expansion of e.g.f. Product_{i&gt;k} exp(x^i).
 * @author Gregory Morse
 */
public class A293053 extends ExponentialSeriesArray {

  /** Construct the sequence. */
  public A293053() {
    super(0, 0, 0, "exp(x^(K+1)/(1-x))");
  }
}
