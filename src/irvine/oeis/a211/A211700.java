package irvine.oeis.a211;

import irvine.oeis.RestrictedGrowthWordSequence;
import irvine.oeis.RestrictedGrowthWordSequence.Rule;

/**
 * A211700 T(n,k)=Number of nonnegative integer arrays of length n+2k-2 with new values introduced in order 0 upwards and every value appearing only in runs of at least k.
 * upwards and every value appearing only in runs of at least k.
 * @author Gregory Morse
 */
public class A211700 extends RestrictedGrowthWordSequence {

  /** Construct the sequence. */
  public A211700() {
    super(Rule.MINIMUM_RUN, 0);
  }
}
