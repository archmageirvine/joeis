package irvine.oeis.a262;

import irvine.oeis.BoundedUpDownPermutation;

/**
 * A262126 Number of permutations p of [n] such that the up-down signature of p has nonnegative partial sums with a maximal value &lt;= 2.
 * @author Gregory Morse
 */
public class A262126 extends BoundedUpDownPermutation {

  /** Construct the sequence. */
  public A262126() {
    super(0, 2, false, false);
  }
}
