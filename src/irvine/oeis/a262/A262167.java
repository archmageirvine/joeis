package irvine.oeis.a262;

import irvine.oeis.BoundedUpDownPermutation;

/**
 * A262167 Number of permutations p of [n] such that the up-down signature of 0,p has nonnegative partial sums with a maximal value &lt;= 5.
 * @author Gregory Morse
 */
public class A262167 extends BoundedUpDownPermutation {

  /** Construct the sequence. */
  public A262167() {
    super(0, 5, true, false);
  }
}
