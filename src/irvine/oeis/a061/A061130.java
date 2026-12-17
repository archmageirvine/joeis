package irvine.oeis.a061;

import irvine.oeis.gf.EgfSequence;

/**
 * A061130 Number of degree-n even permutations of order dividing 6.
 * @author Georg Fischer
 */
public class A061130 extends EgfSequence {

  /** Construct the sequence. */
  public A061130() {
    super(0, "1/2*exp(x+1/2*x^2+1/3*x^3+1/6*x^6)+1/2*exp(x-1/2*x^2+1/3*x^3-1/6*x^6)");
  }
}
