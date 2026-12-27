package irvine.oeis.a006;

import irvine.oeis.recur.GeneratingFunctionSequence;

/**
 * A006363 Number of antichains (or order ideals) in the poset B_4 X [n]; or size of the distributive lattice J(B_4 X [n]).
 * @author Gregory Morse
 */
public class A006363 extends GeneratingFunctionSequence {

  // For P = B_4, order ideals of P X [n] correspond to order-preserving
  // maps P -> [n+1]. The numerator counts linear extensions by descents
  // in lexicographic labeling; the denominator is (1-x)^(|P|+1).

  /** Construct the sequence. */
  public A006363() {
    super(0, "[1,151,4861,54239,251264,529676,529676,251264,54239,4861,151,1]", "[1,-17,136,-680,2380,-6188,12376,-19448,24310,-24310,19448,-12376,6188,-2380,680,-136,17,-1]");
  }
}
