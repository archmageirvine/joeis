package irvine.oeis.a262;

import irvine.oeis.BoundedUpDownPermutation;

/**
 * A262168 Number of permutations p of [n] such that the up-down signature of 0,p has nonnegative partial sums with a maximal value &lt;= 6.
 * @author Gregory Morse
 */
public class A262168 extends BoundedUpDownPermutation {

  /** Construct the sequence. */
  public A262168() {
    super(0, 6, true, false);
  }
}
