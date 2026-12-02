package irvine.oeis.a262;

import irvine.oeis.BoundedUpDownPermutation;

/**
 * A262129 Number of permutations p of [n] such that the up-down signature of p has nonnegative partial sums with a maximal value &lt;= 4.
 * @author Gregory Morse
 */
public class A262129 extends BoundedUpDownPermutation {

  /** Construct the sequence. */
  public A262129() {
    super(0, 4, false, false);
  }
}
