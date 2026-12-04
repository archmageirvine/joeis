package irvine.oeis.a211;

import irvine.oeis.RestrictedGrowthWordSequence;
import irvine.oeis.RestrictedGrowthWordSequence.Rule;

/**
 * A211846 Number of nonnegative integer arrays of length n+11 with new values 0 upwards introduced in order, no three adjacent elements all unequal, and containing the value 6.
 * three adjacent elements all unequal, and containing the value 6.
 * @author Gregory Morse
 */
public class A211846 extends RestrictedGrowthWordSequence {

  /** Construct the sequence. */
  public A211846() {
    super(Rule.NO_DISTINCT_TRIPLE, 5);
  }
}
