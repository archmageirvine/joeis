package irvine.oeis.a211;

import irvine.oeis.RestrictedGrowthWordSequence;
import irvine.oeis.RestrictedGrowthWordSequence.Rule;

/**
 * A211698 Number of nonnegative integer arrays of length n+2*6-2 with new values introduced in order 0 upwards and every value appearing only in runs of at least 6.
 * every value appearing only in runs of at least 6.
 * @author Gregory Morse
 */
public class A211698 extends RestrictedGrowthWordSequence {

  /** Construct the sequence. */
  public A211698() {
    super(Rule.MINIMUM_RUN, 6);
  }
}
