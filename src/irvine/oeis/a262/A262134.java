package irvine.oeis.a262;

import irvine.oeis.BoundedUpDownPermutation;

/**
 * A262134 Number of permutations p of [n] such that the up-down signature of p has nonnegative partial sums with a maximal value &lt;= 9.
 * @author Gregory Morse
 */
public class A262134 extends BoundedUpDownPermutation {

  /** Construct the sequence. */
  public A262134() {
    super(0, 9, false, false);
  }
}
