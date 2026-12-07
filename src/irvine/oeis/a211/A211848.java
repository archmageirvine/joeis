package irvine.oeis.a211;

import irvine.oeis.RestrictedGrowthWordSequence;
import irvine.oeis.RestrictedGrowthWordSequence.Rule;

/**
 * A211848 Number of nonnegative integer arrays of length n+15 with new values 0 upwards introduced in order, no three adjacent elements all unequal, and containing the value 8.
 * three adjacent elements all unequal, and containing the value 8.
 * @author Gregory Morse
 */
public class A211848 extends RestrictedGrowthWordSequence {

  /** Construct the sequence. */
  public A211848() {
    super(Rule.NO_DISTINCT_TRIPLE, 7);
  }
}
