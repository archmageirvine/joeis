package irvine.oeis.a211;

import irvine.oeis.RestrictedGrowthWordSequence;
import irvine.oeis.RestrictedGrowthWordSequence.Rule;

/**
 * A211560 Number of nonnegative integer arrays of length n+6 with new values 0 upwards introduced in order, and containing the value 6.
 * containing the value 6.
 * @author Gregory Morse
 */
public class A211560 extends RestrictedGrowthWordSequence {

  /** Construct the sequence. */
  public A211560() {
    super(Rule.UNRESTRICTED, 7);
  }
}
