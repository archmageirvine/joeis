package irvine.oeis.a211;

import irvine.oeis.RestrictedGrowthWordSequence;
import irvine.oeis.RestrictedGrowthWordSequence.Rule;

/**
 * A211847 Number of nonnegative integer arrays of length n+13 with new values 0 upwards introduced in order, no three adjacent elements all unequal, and containing the value 7.
 * three adjacent elements all unequal, and containing the value 7.
 * @author Gregory Morse
 */
public class A211847 extends RestrictedGrowthWordSequence {

  /** Construct the sequence. */
  public A211847() {
    super(Rule.NO_DISTINCT_TRIPLE, 6);
  }
}
