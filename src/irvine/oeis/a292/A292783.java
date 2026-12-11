package irvine.oeis.a292;

import irvine.oeis.triangle.ExponentialSeriesArray;

/**
 * A292783 Square array A(n,k), n&gt;=0, k&gt;=0, read by antidiagonals, where column k is the expansion of e.g.f. 1/sqrt(1 - 2*k*x).
 * @author Gregory Morse
 */
public class A292783 extends ExponentialSeriesArray {

  /** Construct the sequence. */
  public A292783() {
    super(0, 0, 0, "1/sqrt(1-2*K*x)");
  }
}
