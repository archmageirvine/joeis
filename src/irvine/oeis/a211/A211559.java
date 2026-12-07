package irvine.oeis.a211;

import irvine.oeis.RestrictedGrowthWordSequence;
import irvine.oeis.RestrictedGrowthWordSequence.Rule;

/**
 * A211559 Number of nonnegative integer arrays of length n+5 with new values 0 upwards introduced in order, and containing the value 5.
 * containing the value 5.
 * @author Gregory Morse
 */
public class A211559 extends RestrictedGrowthWordSequence {

  /** Construct the sequence. */
  public A211559() {
    super(Rule.UNRESTRICTED, 6);
  }
}
