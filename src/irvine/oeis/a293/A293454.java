package irvine.oeis.a293;

import irvine.oeis.gf.WeightedSelfComposition;

/**
 * A293454 G.f.: A(x) satisfies: A( 7*x - 6*A(x) ) = x - 25*x^2.
 * @author Gregory Morse
 */
public class A293454 extends WeightedSelfComposition {

  /** Construct the sequence. */
  public A293454() {
    super(1, -6, -25);
  }
}
