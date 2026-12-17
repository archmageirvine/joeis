package irvine.oeis.a291;

import irvine.oeis.gf.BinomialComposition;

/**
 * A291313 G.f. A(x) satisfies: A(2*A(x)^2 - 16*A(x)^3) = 2*x^2.
 * @author Gregory Morse
 */
public class A291313 extends BinomialComposition {

  /** Construct the sequence. */
  public A291313() {
    super(2, 2, -16, 0);
  }
}
