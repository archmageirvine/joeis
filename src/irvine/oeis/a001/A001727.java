package irvine.oeis.a001;

import irvine.oeis.FiniteSequence;
import irvine.oeis.ReedMullerWeights;

/**
 * A001727 Weight distribution of [64,42,8] 3rd-order Reed-Muller code of length 64.
 * @author Sean A. Irvine
 */
public class A001727 extends FiniteSequence {

  /** Construct the sequence. */
  public A001727() {
    super(ReedMullerWeights.dual(6));
  }
}
