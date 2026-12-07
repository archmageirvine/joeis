package irvine.oeis.a211;

import irvine.oeis.RestrictedGrowthWordSequence;
import irvine.oeis.RestrictedGrowthWordSequence.Rule;

/**
 * A211831 Number of nonnegative integer arrays of length n+4 with new values 0 upwards introduced in order, no three adjacent elements equal, and containing the value 4.
 * three adjacent elements equal, and containing the value 4.
 * @author Gregory Morse
 */
public class A211831 extends RestrictedGrowthWordSequence {

  /** Construct the sequence. */
  public A211831() {
    super(Rule.NO_EQUAL_TRIPLE, 3);
  }
}
