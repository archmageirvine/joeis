package irvine.oeis.a211;

import irvine.oeis.RestrictedGrowthWordSequence;
import irvine.oeis.RestrictedGrowthWordSequence.Rule;

/**
 * A211830 Number of nonnegative integer arrays of length n+3 with new values 0 upwards introduced in order, no three adjacent elements equal, and containing the value 3.
 * three adjacent elements equal, and containing the value 3.
 * @author Gregory Morse
 */
public class A211830 extends RestrictedGrowthWordSequence {

  /** Construct the sequence. */
  public A211830() {
    super(Rule.NO_EQUAL_TRIPLE, 2);
  }
}
