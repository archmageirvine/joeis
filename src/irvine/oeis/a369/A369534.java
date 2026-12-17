package irvine.oeis.a369;

import irvine.oeis.gf.BinomialComposition;

/**
 * A369534 G.f. A(x) satisfies: A( 4*A(x)^4 - 64*A(x)^5 ) = 4*x^4.
 * @author Gregory Morse
 */
public class A369534 extends BinomialComposition {

  /** Construct the sequence. */
  public A369534() {
    super(4, 4, -64, 0);
  }
}
