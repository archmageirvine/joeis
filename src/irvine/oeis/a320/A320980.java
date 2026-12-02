package irvine.oeis.a320;

import irvine.oeis.BoundedUpDownPermutation;

/**
 * A320980 Number of permutations p of [n] such that the up-down signature of p has nonnegative partial sums with a maximal value of six.
 * @author Gregory Morse
 */
public class A320980 extends BoundedUpDownPermutation {

  /** Construct the sequence. */
  public A320980() {
    super(6, 6, false, true);
  }
}
