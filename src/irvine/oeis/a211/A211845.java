package irvine.oeis.a211;

import irvine.oeis.RestrictedGrowthWordSequence;
import irvine.oeis.RestrictedGrowthWordSequence.Rule;

/**
 * A211845 Number of nonnegative integer arrays of length n+9 with new values 0 upwards introduced in order, no three adjacent elements all unequal, and containing the value 5.
 * three adjacent elements all unequal, and containing the value 5.
 * @author Gregory Morse
 */
public class A211845 extends RestrictedGrowthWordSequence {

  /** Construct the sequence. */
  public A211845() {
    super(Rule.NO_DISTINCT_TRIPLE, 4);
  }
}
