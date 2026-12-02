package irvine.oeis.a262;

import irvine.oeis.BoundedUpDownPermutation;

/**
 * A262171 Number of permutations p of [n] such that the up-down signature of 0,p has nonnegative partial sums with a maximal value &lt;= 9.
 * @author Gregory Morse
 */
public class A262171 extends BoundedUpDownPermutation {

  /** Construct the sequence. */
  public A262171() {
    super(0, 9, true, false);
  }
}
