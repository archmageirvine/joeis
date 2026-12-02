package irvine.oeis.a262;

import irvine.oeis.BoundedUpDownPermutation;

/**
 * A262131 Number of permutations p of [n] such that the up-down signature of p has nonnegative partial sums with a maximal value &lt;= 6.
 * @author Gregory Morse
 */
public class A262131 extends BoundedUpDownPermutation {

  /** Construct the sequence. */
  public A262131() {
    super(0, 6, false, false);
  }
}
