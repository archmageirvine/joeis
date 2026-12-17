package irvine.oeis.a006;

import irvine.oeis.FiniteSequence;
import irvine.oeis.ReedMullerWeights;

/**
 * A006006 Weight distribution of [ 128,29,32 ] 2nd-order Reed-Muller code.
 * @author Sean A. Irvine
 */
public class A006006 extends FiniteSequence {

  /** Construct the sequence. */
  public A006006() {
    super(ReedMullerWeights.secondOrder(7));
  }
}
