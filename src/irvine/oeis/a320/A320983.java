package irvine.oeis.a320;

import irvine.oeis.BoundedUpDownPermutation;

/**
 * A320983 Number of permutations p of [n] such that the up-down signature of p has nonnegative partial sums with a maximal value of nine.
 * @author Gregory Morse
 */
public class A320983 extends BoundedUpDownPermutation {

  /** Construct the sequence. */
  public A320983() {
    super(9, 9, false, true);
  }
}
