package irvine.oeis.a061;

import irvine.oeis.gf.EgfSequence;

/**
 * A061132 Number of degree-n even permutations of order dividing 10.
 * @author Georg Fischer
 */
public class A061132 extends EgfSequence {

  /** Construct the sequence. */
  public A061132() {
    super(0, "1/2*exp(x+1/2*x^2+1/5*x^5+1/10*x^10)+1/2*exp(x-1/2*x^2+1/5*x^5-1/10*x^10)");
  }
}
