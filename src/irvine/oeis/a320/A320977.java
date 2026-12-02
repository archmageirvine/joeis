package irvine.oeis.a320;

import irvine.oeis.BoundedUpDownPermutation;

/**
 * A320977 Number of permutations p of [n] such that the up-down signature of p has nonnegative partial sums with a maximal value of three.
 * @author Gregory Morse
 */
public class A320977 extends BoundedUpDownPermutation {

  /** Construct the sequence. */
  public A320977() {
    super(3, 3, false, true);
  }
}
