package irvine.oeis.a211;

import irvine.oeis.RestrictedGrowthWordSequence;
import irvine.oeis.RestrictedGrowthWordSequence.Rule;

/**
 * A211833 Number of nonnegative integer arrays of length n+6 with new values 0 upwards introduced in order, no three adjacent elements equal, and containing the value 6.
 * three adjacent elements equal, and containing the value 6.
 * @author Gregory Morse
 */
public class A211833 extends RestrictedGrowthWordSequence {

  /** Construct the sequence. */
  public A211833() {
    super(Rule.NO_EQUAL_TRIPLE, 5);
  }
}
