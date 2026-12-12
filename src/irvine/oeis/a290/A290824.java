package irvine.oeis.a290;

import irvine.oeis.triangle.ExponentialSeriesArray;

/**
 * A290824 Square array A(n,k), n &gt;= 0, k &gt;= 0, read by antidiagonals, where column k is the expansion of e.g.f. exp(k*x)/(1 + LambertW(-x)).
 * @author Gregory Morse
 */
public class A290824 extends ExponentialSeriesArray {

  /** Construct the sequence. */
  public A290824() {
    super(0, 0, 0, "exp(K*x)/(1+lambertw(-x))");
  }
}
