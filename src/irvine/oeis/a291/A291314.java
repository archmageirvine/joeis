package irvine.oeis.a291;

import irvine.oeis.gf.BinomialComposition;

/**
 * A291314 G.f. A(x) satisfies: A( 2*A(x)^2 - 8*A(x)^3 ) = 2*x^2.
 * @author Gregory Morse
 */
public class A291314 extends BinomialComposition {

  /** Construct the sequence. */
  public A291314() {
    super(2, 2, -8, 0);
  }
}
