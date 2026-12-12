package irvine.oeis.a294;

import irvine.oeis.triangle.ExponentialSeriesArray;

/**
 * A294118 Square array A(n,k), n &gt;= 0, k &gt;= 0, read by antidiagonals, where column k is the expansion of e.g.f.: exp(k*((1+x)^k - 1)).
 * @author Gregory Morse
 */
public class A294118 extends ExponentialSeriesArray {

  /** Construct the sequence. */
  public A294118() {
    super(0, 0, 0, "exp(K*((1+x)^K-1))");
  }
}
