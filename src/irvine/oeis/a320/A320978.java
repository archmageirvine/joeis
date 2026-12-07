package irvine.oeis.a320;

import irvine.oeis.BoundedUpDownPermutation;

/**
 * A320978 Number of permutations p of [n] such that the up-down signature of p has nonnegative partial sums with a maximal value of four.
 * @author Gregory Morse
 */
public class A320978 extends BoundedUpDownPermutation {

  /** Construct the sequence. */
  public A320978() {
    super(4, 4, false, true);
  }
}
