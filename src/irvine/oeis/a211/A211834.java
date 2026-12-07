package irvine.oeis.a211;

import irvine.oeis.RestrictedGrowthWordSequence;
import irvine.oeis.RestrictedGrowthWordSequence.Rule;

/**
 * A211834 Number of nonnegative integer arrays of length n+7 with new values 0 upwards introduced in order, no three adjacent elements equal, and containing the value 7.
 * three adjacent elements equal, and containing the value 7.
 * @author Gregory Morse
 */
public class A211834 extends RestrictedGrowthWordSequence {

  /** Construct the sequence. */
  public A211834() {
    super(Rule.NO_EQUAL_TRIPLE, 6);
  }
}
