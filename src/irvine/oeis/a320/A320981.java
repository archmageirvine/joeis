package irvine.oeis.a320;

import irvine.oeis.BoundedUpDownPermutation;

/**
 * A320981 Number of permutations p of [n] such that the up-down signature of p has nonnegative partial sums with a maximal value of seven.
 * @author Gregory Morse
 */
public class A320981 extends BoundedUpDownPermutation {

  /** Construct the sequence. */
  public A320981() {
    super(7, 7, false, true);
  }
}
