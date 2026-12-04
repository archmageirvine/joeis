package irvine.oeis.a211;

import irvine.oeis.RestrictedGrowthWordSequence;
import irvine.oeis.RestrictedGrowthWordSequence.Rule;

/**
 * A211695 Number of nonnegative integer arrays of length n+2*3-2 with new values introduced in order 0 upwards and every value appearing only in runs of at least 3.
 * every value appearing only in runs of at least 3.
 * @author Gregory Morse
 */
public class A211695 extends RestrictedGrowthWordSequence {

  /** Construct the sequence. */
  public A211695() {
    super(Rule.MINIMUM_RUN, 3);
  }
}
