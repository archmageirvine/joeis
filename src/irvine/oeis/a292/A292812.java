package irvine.oeis.a292;

import irvine.oeis.gf.WeightedSelfComposition;

/**
 * A292812 G.f.: A(x) satisfies: A( 4*x - 3*A(x) ) = x - 4*x^2.
 * @author Gregory Morse
 */
public class A292812 extends WeightedSelfComposition {

  /** Construct the sequence. */
  public A292812() {
    super(1, -3, -4);
  }
}
