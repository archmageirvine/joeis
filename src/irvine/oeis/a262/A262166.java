package irvine.oeis.a262;

import irvine.oeis.BoundedUpDownPermutation;

/**
 * A262166 Number of permutations p of [n] such that the up-down signature of 0,p has nonnegative partial sums with a maximal value &lt;= 4.
 * @author Gregory Morse
 */
public class A262166 extends BoundedUpDownPermutation {

  /** Construct the sequence. */
  public A262166() {
    super(0, 4, true, false);
  }
}
