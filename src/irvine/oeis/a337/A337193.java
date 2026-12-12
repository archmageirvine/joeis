package irvine.oeis.a337;

import irvine.oeis.DescentSetPermutationSequence;

/**
 * A337193 Total number of inversions in all permutations of [n] where the descent set equals the subset of odd elements in [n-1].
 * @author Gregory Morse
 */
public class A337193 extends DescentSetPermutationSequence {

  /** Construct the sequence. */
  public A337193() {
    super(i -> (i & 1) == 1, true);
  }
}
