package irvine.oeis.a262;

import irvine.oeis.BoundedUpDownPermutation;

/**
 * A262132 Number of permutations p of [n] such that the up-down signature of p has nonnegative partial sums with a maximal value &lt;= 7.
 * @author Gregory Morse
 */
public class A262132 extends BoundedUpDownPermutation {

  /** Construct the sequence. */
  public A262132() {
    super(0, 7, false, false);
  }
}
