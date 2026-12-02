package irvine.oeis.a262;

import irvine.oeis.BoundedUpDownPermutation;

/**
 * A262172 Number of permutations p of [n] such that the up-down signature of 0,p has nonnegative partial sums with a maximal value &lt;= 10.
 * @author Gregory Morse
 */
public class A262172 extends BoundedUpDownPermutation {

  /** Construct the sequence. */
  public A262172() {
    super(0, 10, true, false);
  }
}
