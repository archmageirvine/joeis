package irvine.oeis.a293;

import irvine.oeis.gf.WeightedSelfComposition;

/**
 * A293455 G.f.: A(x) satisfies: A( 8*x - 7*A(x) ) = x - 36*x^2.
 * @author Gregory Morse
 */
public class A293455 extends WeightedSelfComposition {

  /** Construct the sequence. */
  public A293455() {
    super(1, -7, -36);
  }
}
