package irvine.oeis.a369;

import irvine.oeis.gf.BinomialComposition;

/**
 * A369533 G.f. A(x) satisfies: A( 3*A(x)^3 - 81*A(x)^4 ) = 3*x^3.
 * @author Gregory Morse
 */
public class A369533 extends BinomialComposition {

  /** Construct the sequence. */
  public A369533() {
    super(3, 3, -81, 0);
  }
}
