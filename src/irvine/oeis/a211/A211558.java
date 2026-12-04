package irvine.oeis.a211;

import irvine.oeis.RestrictedGrowthWordSequence;
import irvine.oeis.RestrictedGrowthWordSequence.Rule;

/**
 * A211558 Number of nonnegative integer arrays of length n+4 with new values 0 upwards introduced in order, and containing the value 4.
 * containing the value 4.
 * @author Gregory Morse
 */
public class A211558 extends RestrictedGrowthWordSequence {

  /** Construct the sequence. */
  public A211558() {
    super(Rule.UNRESTRICTED, 5);
  }
}
