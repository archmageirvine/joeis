package irvine.oeis.a292;

import irvine.oeis.gf.WeightedSelfComposition;

/**
 * A292811 G.f.: A(x) satisfies: A( A(x) - x ) = 2*x + 9*x^2.
 * @author Gregory Morse
 */
public class A292811 extends WeightedSelfComposition {

  /** Construct the sequence. */
  public A292811() {
    super(2, 1, 9);
  }
}
