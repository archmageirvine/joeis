package irvine.oeis.a320;

import irvine.oeis.BoundedUpDownPermutation;

/**
 * A320976 Number of permutations p of [n] such that the up-down signature of p has nonnegative partial sums with a maximal value of two.
 * @author Gregory Morse
 */
public class A320976 extends BoundedUpDownPermutation {

  /** Construct the sequence. */
  public A320976() {
    super(2, 2, false, true);
  }
}
