package irvine.oeis.a211;

import irvine.oeis.RestrictedGrowthWordSequence;
import irvine.oeis.RestrictedGrowthWordSequence.Rule;

/**
 * A211697 Number of nonnegative integer arrays of length n+2*5-2 with new values introduced in order 0 upwards and every value appearing only in runs of at least 5.
 * every value appearing only in runs of at least 5.
 * @author Gregory Morse
 */
public class A211697 extends RestrictedGrowthWordSequence {

  /** Construct the sequence. */
  public A211697() {
    super(Rule.MINIMUM_RUN, 5);
  }
}
