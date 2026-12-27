package irvine.oeis.a006;

import irvine.oeis.recur.GeneratingFunctionSequence;

/**
 * A006362 Antichains (or order ideals) in the poset 2*2*5*n or size of the distributive lattice J(2*2*5*n).
 * @author Gregory Morse
 */
public class A006362 extends GeneratingFunctionSequence {

  // For P = 2*2*5, order ideals of P X [n] correspond to order-preserving
  // maps P -> [n+1]. The numerator counts linear extensions by descents
  // in lexicographic labeling; the denominator is (1-x)^(|P|+1).

  /** Construct the sequence. */
  public A006362() {
    super(0, "[1,175,7290,112674,786403,2747265,5073614,5073614,2747265,786403,112674,7290,175,1]", "[1,-21,210,-1330,5985,-20349,54264,-116280,203490,-293930,352716,-352716,293930,-203490,116280,-54264,20349,-5985,1330,-210,21,-1]");
  }
}
