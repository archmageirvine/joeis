package irvine.oeis.a061;

import irvine.oeis.gf.EgfSequence;

/**
 * A061126 Number of degree-n permutations of order exactly 16.
 * @author Georg Fischer
 */
public class A061126 extends EgfSequence {

  /** Construct the sequence. */
  public A061126() {
    super(1, "-exp(x+1/2*x^2+1/4*x^4+1/8*x^8)+exp(x+1/2*x^2+1/4*x^4+1/8*x^8+1/16*x^16)");
  }
}
