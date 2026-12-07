package irvine.oeis.a262;

import irvine.oeis.BoundedUpDownPermutation;

/**
 * A262170 Number of permutations p of [n] such that the up-down signature of 0,p has nonnegative partial sums with a maximal value &lt;= 8.
 * @author Gregory Morse
 */
public class A262170 extends BoundedUpDownPermutation {

  /** Construct the sequence. */
  public A262170() {
    super(0, 8, true, false);
  }
}
