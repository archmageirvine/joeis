package irvine.oeis.a211;

import irvine.oeis.RestrictedGrowthWordSequence;
import irvine.oeis.RestrictedGrowthWordSequence.Rule;

/**
 * A211699 Number of nonnegative integer arrays of length n+2*7-2 with new values introduced in order 0 upwards and every value appearing only in runs of at least 7.
 * every value appearing only in runs of at least 7.
 * @author Gregory Morse
 */
public class A211699 extends RestrictedGrowthWordSequence {

  /** Construct the sequence. */
  public A211699() {
    super(Rule.MINIMUM_RUN, 7);
  }
}
