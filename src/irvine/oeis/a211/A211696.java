package irvine.oeis.a211;

import irvine.oeis.RestrictedGrowthWordSequence;
import irvine.oeis.RestrictedGrowthWordSequence.Rule;

/**
 * A211696 Number of nonnegative integer arrays of length n+2*4-2 with new values introduced in order 0 upwards and every value appearing only in runs of at least 4.
 * every value appearing only in runs of at least 4.
 * @author Gregory Morse
 */
public class A211696 extends RestrictedGrowthWordSequence {

  /** Construct the sequence. */
  public A211696() {
    super(Rule.MINIMUM_RUN, 4);
  }
}
