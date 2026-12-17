package irvine.oeis.a369;

import irvine.oeis.gf.BinomialComposition;

/**
 * A369535 G.f. A(x) satisfies: A( 5*A(x)^5 - 125*A(x)^6 ) = 5*x^5.
 * @author Gregory Morse
 */
public class A369535 extends BinomialComposition {

  /** Construct the sequence. */
  public A369535() {
    super(5, 5, -125, 0);
  }
}
