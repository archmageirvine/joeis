package irvine.oeis.a293;

import irvine.oeis.gf.WeightedSelfComposition;

/**
 * A293456 G.f.: A(x) satisfies: A( 9*x - 8*A(x) ) = x - 49*x^2.
 * @author Gregory Morse
 */
public class A293456 extends WeightedSelfComposition {

  /** Construct the sequence. */
  public A293456() {
    super(1, -8, -49);
  }
}
