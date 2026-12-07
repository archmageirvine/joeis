package irvine.oeis.a262;

import irvine.oeis.BoundedUpDownPermutation;

/**
 * A262135 Number of permutations p of [n] such that the up-down signature of p has nonnegative partial sums with a maximal value &lt;= 10.
 * @author Gregory Morse
 */
public class A262135 extends BoundedUpDownPermutation {

  /** Construct the sequence. */
  public A262135() {
    super(0, 10, false, false);
  }
}
