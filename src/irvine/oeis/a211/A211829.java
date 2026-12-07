package irvine.oeis.a211;

import irvine.oeis.RestrictedGrowthWordSequence;
import irvine.oeis.RestrictedGrowthWordSequence.Rule;

/**
 * A211829 Number of nonnegative integer arrays of length n+2 with new values 0 upwards introduced in order, no three adjacent elements equal, and containing the value 2.
 * three adjacent elements equal, and containing the value 2.
 * @author Gregory Morse
 */
public class A211829 extends RestrictedGrowthWordSequence {

  /** Construct the sequence. */
  public A211829() {
    super(Rule.NO_EQUAL_TRIPLE, 1);
  }
}
