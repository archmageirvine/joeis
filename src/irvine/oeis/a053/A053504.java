package irvine.oeis.a053;

import irvine.oeis.gf.EgfSequence;

/**
 * A053504 Number of degree-n permutations of order dividing 24.
 * @author Georg Fischer
 */
public class A053504 extends EgfSequence {

  /** Construct the sequence. */
  public A053504() {
    super(0, "exp(x+x^2/2+x^3/3+x^4/4+x^6/6+x^8/8+x^12/12+x^24/24)");
  }
}
