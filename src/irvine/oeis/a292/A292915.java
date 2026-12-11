package irvine.oeis.a292;

import irvine.oeis.triangle.ExponentialSeriesArray;

/**
 * A292915 Square array A(n, k) read by descending antidiagonals, where column k is the expansion of the e.g.f. exp(k*x)/(2 - exp(x)).
 * @author Gregory Morse
 */
public class A292915 extends ExponentialSeriesArray {

  /** Construct the sequence. */
  public A292915() {
    super(0, 0, 0, "exp(K*x)/(2-exp(x))");
  }
}
