package irvine.oeis.a290;

import irvine.oeis.gf.BinomialComposition;

/**
 * A290958 G.f. A(x) satisfies: A( 2*A(x)^2 + 4*A(x)^3 ) = 2*x^2 - 4*x^3.
 * @author Gregory Morse
 */
public class A290958 extends BinomialComposition {

  /** Construct the sequence. */
  public A290958() {
    super(2, 2, 4, -4);
  }
}
