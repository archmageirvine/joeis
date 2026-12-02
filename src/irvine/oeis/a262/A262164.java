package irvine.oeis.a262;

import irvine.oeis.BoundedUpDownPermutation;

/**
 * A262164 Number of permutations p of [n] such that the up-down signature of 0,p has nonnegative partial sums with a maximal value &lt;= 2.
 * @author Gregory Morse
 */
public class A262164 extends BoundedUpDownPermutation {

  /** Construct the sequence. */
  public A262164() {
    super(0, 2, true, false);
  }
}
