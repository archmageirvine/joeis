package irvine.oeis.a262;

import irvine.oeis.BoundedUpDownPermutation;

/**
 * A262165 Number of permutations p of [n] such that the up-down signature of 0,p has nonnegative partial sums with a maximal value &lt;= 3.
 * @author Gregory Morse
 */
public class A262165 extends BoundedUpDownPermutation {

  /** Construct the sequence. */
  public A262165() {
    super(0, 3, true, false);
  }
}
