package irvine.oeis.a211;

import irvine.oeis.RestrictedGrowthWordSequence;
import irvine.oeis.RestrictedGrowthWordSequence.Rule;

/**
 * A211842 Number of nonnegative integer arrays of length n+3 with new values 0 upwards introduced in order, no three adjacent elements all unequal, and containing the value 2.
 * three adjacent elements all unequal, and containing the value 2.
 * @author Gregory Morse
 */
public class A211842 extends RestrictedGrowthWordSequence {

  /** Construct the sequence. */
  public A211842() {
    super(Rule.NO_DISTINCT_TRIPLE, 1);
  }
}
