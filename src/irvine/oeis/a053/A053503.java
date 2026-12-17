package irvine.oeis.a053;

import irvine.oeis.gf.EgfSequence;

/**
 * A053503 Number of degree-n permutations of order dividing 16.
 * @author Georg Fischer
 */
public class A053503 extends EgfSequence {

  /** Construct the sequence. */
  public A053503() {
    super(0, "exp(x+x^2/2+x^4/4+x^8/8+x^16/16)");
  }
}
