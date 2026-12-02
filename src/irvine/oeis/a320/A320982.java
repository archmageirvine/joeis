package irvine.oeis.a320;

import irvine.oeis.BoundedUpDownPermutation;

/**
 * A320982 Number of permutations p of [n] such that the up-down signature of p has nonnegative partial sums with a maximal value of eight.
 * @author Gregory Morse
 */
public class A320982 extends BoundedUpDownPermutation {

  /** Construct the sequence. */
  public A320982() {
    super(8, 8, false, true);
  }
}
