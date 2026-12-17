package irvine.oeis.a271;

import irvine.oeis.gf.BinomialComposition;

/**
 * A271961 G.f. A(x) satisfies: A( 4*A(x)^2 - 16*A(x)^3 ) = 4*x^2.
 * @author Gregory Morse
 */
public class A271961 extends BinomialComposition {

  /** Construct the sequence. */
  public A271961() {
    super(2, 4, -16, 0);
  }
}
