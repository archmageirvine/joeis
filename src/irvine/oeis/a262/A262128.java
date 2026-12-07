package irvine.oeis.a262;

import irvine.oeis.BoundedUpDownPermutation;

/**
 * A262128 Number of permutations p of [n] such that the up-down signature of p has nonnegative partial sums with a maximal value &lt;= 3.
 * @author Gregory Morse
 */
public class A262128 extends BoundedUpDownPermutation {

  /** Construct the sequence. */
  public A262128() {
    super(0, 3, false, false);
  }
}
