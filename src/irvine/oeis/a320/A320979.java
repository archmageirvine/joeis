package irvine.oeis.a320;

import irvine.oeis.BoundedUpDownPermutation;

/**
 * A320979 Number of permutations p of [n] such that the up-down signature of p has nonnegative partial sums with a maximal value of five.
 * @author Gregory Morse
 */
public class A320979 extends BoundedUpDownPermutation {

  /** Construct the sequence. */
  public A320979() {
    super(5, 5, false, true);
  }
}
