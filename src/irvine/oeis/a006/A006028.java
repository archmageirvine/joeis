package irvine.oeis.a006;

import irvine.oeis.FiniteSequence;
import irvine.oeis.ReedMullerWeights;

/**
 * A006028 Weight distribution of [ 128,99,8 ] 4th-order Reed-Muller code RM(4,7).
 * @author Sean A. Irvine
 */
public class A006028 extends FiniteSequence {

  /** Construct the sequence. */
  public A006028() {
    super(ReedMullerWeights.dual(7));
  }
}

