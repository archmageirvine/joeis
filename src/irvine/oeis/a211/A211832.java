package irvine.oeis.a211;

import irvine.oeis.RestrictedGrowthWordSequence;
import irvine.oeis.RestrictedGrowthWordSequence.Rule;

/**
 * A211832 Number of nonnegative integer arrays of length n+5 with new values 0 upwards introduced in order, no three adjacent elements equal, and containing the value 5.
 * three adjacent elements equal, and containing the value 5.
 * @author Gregory Morse
 */
public class A211832 extends RestrictedGrowthWordSequence {

  /** Construct the sequence. */
  public A211832() {
    super(Rule.NO_EQUAL_TRIPLE, 4);
  }
}
