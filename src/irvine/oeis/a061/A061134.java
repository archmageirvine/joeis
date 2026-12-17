package irvine.oeis.a061;

import irvine.oeis.gf.EgfSequence;

/**
 * A061134 Number of degree-n even permutations of order exactly 8.
 * @author Georg Fischer
 * @author Sean A. Irvine
 */
public class A061134 extends EgfSequence {

  /** Construct the sequence. */
  public A061134() {
    super(1, "-1/2*exp(x+1/2*x^2+1/4*x^4)-1/2*exp(x-1/2*x^2-1/4*x^4)+1/2*exp(x+1/2*x^2+1/4*x^4+1/8*x^8)+1/2*exp(x-1/2*x^2-1/4*x^4-1/8*x^8)");
  }
}
