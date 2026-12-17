package irvine.oeis.a291;

import irvine.oeis.gf.BinomialComposition;

/**
 * A291315 G.f. A(x) satisfies: A( 3*A(x)^3 - 27*A(x)^4 ) = 3*x^3.
 * @author Gregory Morse
 */
public class A291315 extends BinomialComposition {

  /** Construct the sequence. */
  public A291315() {
    super(3, 3, -27, 0);
  }
}
