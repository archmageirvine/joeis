package irvine.oeis.a211;

import irvine.oeis.RestrictedGrowthWordSequence;
import irvine.oeis.RestrictedGrowthWordSequence.Rule;

/**
 * A211843 Number of nonnegative integer arrays of length n+5 with new values 0 upwards introduced in order, no three adjacent elements all unequal, and containing the value 3.
 * three adjacent elements all unequal, and containing the value 3.
 * @author Gregory Morse
 */
public class A211843 extends RestrictedGrowthWordSequence {

  /** Construct the sequence. */
  public A211843() {
    super(Rule.NO_DISTINCT_TRIPLE, 2);
  }
}
