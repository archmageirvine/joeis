package irvine.oeis.a211;

import irvine.oeis.RestrictedGrowthWordSequence;
import irvine.oeis.RestrictedGrowthWordSequence.Rule;

/**
 * A211844 Number of nonnegative integer arrays of length n+7 with new values 0 upwards introduced in order, no three adjacent elements all unequal, and containing the value 4.
 * three adjacent elements all unequal, and containing the value 4.
 * @author Gregory Morse
 */
public class A211844 extends RestrictedGrowthWordSequence {

  /** Construct the sequence. */
  public A211844() {
    super(Rule.NO_DISTINCT_TRIPLE, 3);
  }
}
