package irvine.oeis.a294;

import irvine.oeis.triangle.ExponentialSeriesArray;

/**
 * A294411 Square array A(n,k), n &gt;= 0, k &gt;= 0, read by antidiagonals, where column k is the expansion of e.g.f. -exp(k*x)*LambertW(-x).
 * @author Gregory Morse
 */
public class A294411 extends ExponentialSeriesArray {

  /** Construct the sequence. */
  public A294411() {
    super(0, 0, 0, "-exp(K*x)*lambertw(-x)");
  }
}
