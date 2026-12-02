package irvine.oeis.a262;

import irvine.oeis.BoundedUpDownPermutation;

/**
 * A262133 Number of permutations p of [n] such that the up-down signature of p has nonnegative partial sums with a maximal value &lt;= 8.
 * @author Gregory Morse
 */
public class A262133 extends BoundedUpDownPermutation {

  /** Construct the sequence. */
  public A262133() {
    super(0, 8, false, false);
  }
}
