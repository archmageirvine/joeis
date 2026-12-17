package irvine.oeis.a369;

import irvine.oeis.gf.BinomialComposition;

/**
 * A369532 G.f. A(x) satisfies: A( 3*A(x)^3 - 54*A(x)^4 ) = 3*x^3.
 * @author Gregory Morse
 */
public class A369532 extends BinomialComposition {

  /** Construct the sequence. */
  public A369532() {
    super(3, 3, -54, 0);
  }
}
