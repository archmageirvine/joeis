package irvine.oeis.a292;

import irvine.oeis.triangle.ExponentialSeriesArray;

/**
 * A292975 Square array A(n,k), n &gt;= 0, k &gt;= 0, read by antidiagonals, where column k is the expansion of e.g.f. exp(k*x)*(sec(x) + tan(x)).
 * @author Gregory Morse
 */
public class A292975 extends ExponentialSeriesArray {

  /** Construct the sequence. */
  public A292975() {
    super(0, 0, 0, "exp(K*x)*(sec(x)+tan(x))");
  }
}
