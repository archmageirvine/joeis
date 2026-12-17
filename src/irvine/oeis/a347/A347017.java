package irvine.oeis.a347;

import irvine.oeis.gf.EgfSequence;

/**
 * A347017 a(n) = floor(2^(n-1)) - binomial(n,3) + binomial(n,2) - n + 1.
 * @author Georg Fischer
 */
public class A347017 extends EgfSequence {

  /** Construct the sequence. */
  public A347017() {
    super(0, "exp(x)*(sinh(x)+1-x+x^2/2-x^3/6)");
  }
}
