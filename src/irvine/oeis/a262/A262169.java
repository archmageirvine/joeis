package irvine.oeis.a262;

import irvine.oeis.BoundedUpDownPermutation;

/**
 * A262169 Number of permutations p of [n] such that the up-down signature of 0,p has nonnegative partial sums with a maximal value &lt;= 7.
 * @author Gregory Morse
 */
public class A262169 extends BoundedUpDownPermutation {

  /** Construct the sequence. */
  public A262169() {
    super(0, 7, true, false);
  }
}
