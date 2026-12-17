package irvine.oeis.a292;

import irvine.oeis.gf.WeightedSelfComposition;

/**
 * A292814 G.f.: A(x) satisfies: A( 6*x - 5*A(x) ) = x - 16*x^2.
 * @author Gregory Morse
 */
public class A292814 extends WeightedSelfComposition {

  /** Construct the sequence. */
  public A292814() {
    super(1, -5, -16);
  }
}
