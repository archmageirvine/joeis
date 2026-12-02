package irvine.oeis.a320;

import irvine.oeis.BoundedUpDownPermutation;

/**
 * A320984 Number of permutations p of [n] such that the up-down signature of p has nonnegative partial sums with a maximal value of ten.
 * @author Gregory Morse
 */
public class A320984 extends BoundedUpDownPermutation {

  /** Construct the sequence. */
  public A320984() {
    super(10, 10, false, true);
  }
}
