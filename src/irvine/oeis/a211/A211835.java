package irvine.oeis.a211;

import irvine.oeis.RestrictedGrowthWordSequence;
import irvine.oeis.RestrictedGrowthWordSequence.Rule;

/**
 * A211835 Number of nonnegative integer arrays of length n+8 with new values 0 upwards introduced in order, no three adjacent elements equal, and containing the value 8.
 * three adjacent elements equal, and containing the value 8.
 * @author Gregory Morse
 */
public class A211835 extends RestrictedGrowthWordSequence {

  /** Construct the sequence. */
  public A211835() {
    super(Rule.NO_EQUAL_TRIPLE, 7);
  }
}
