package irvine.oeis.a369;

import irvine.oeis.gf.BinomialComposition;

/**
 * A369531 G.f. A(x) satisfies: A( 2*A(x)^2 - 24*A(x)^3 ) = 2*x^2.
 * @author Gregory Morse
 */
public class A369531 extends BinomialComposition {

  /** Construct the sequence. */
  public A369531() {
    super(2, 2, -24, 0);
  }
}
