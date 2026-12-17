package irvine.oeis.a053;

import irvine.oeis.gf.EgfSequence;

/**
 * A053505 Number of degree-n permutations of order dividing 30.
 * @author Georg Fischer
 */
public class A053505 extends EgfSequence {

  /** Construct the sequence. */
  public A053505() {
    super(0, "exp(x+x^2/2+x^3/3+x^5/5+x^6/6+x^10/10+x^15/15+x^30/30)");
  }
}
