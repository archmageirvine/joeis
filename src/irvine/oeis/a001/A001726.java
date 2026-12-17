package irvine.oeis.a001;

import irvine.oeis.FiniteSequence;
import irvine.oeis.ReedMullerWeights;

/**
 * A001726 Weight distribution of [ 64,22,16 ] 2nd-order Reed-Muller code of length 64.
 * @author Sean A. Irvine
 */
public class A001726 extends FiniteSequence {

  /** Construct the sequence. */
  public A001726() {
    super(ReedMullerWeights.secondOrder(6));
  }
}
