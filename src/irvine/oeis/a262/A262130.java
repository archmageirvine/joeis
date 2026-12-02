package irvine.oeis.a262;

import irvine.oeis.BoundedUpDownPermutation;

/**
 * A262130 Number of permutations p of [n] such that the up-down signature of p has nonnegative partial sums with a maximal value &lt;= 5.
 * @author Gregory Morse
 */
public class A262130 extends BoundedUpDownPermutation {

  /** Construct the sequence. */
  public A262130() {
    super(0, 5, false, false);
  }
}
