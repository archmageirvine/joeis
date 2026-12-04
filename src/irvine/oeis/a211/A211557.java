package irvine.oeis.a211;

import irvine.oeis.RestrictedGrowthWordSequence;
import irvine.oeis.RestrictedGrowthWordSequence.Rule;

/**
 * A211557 Number of nonnegative integer arrays of length n+3 with new values 0 upwards introduced in order, and containing the value 3.
 * containing the value 3.
 * @author Gregory Morse
 */
public class A211557 extends RestrictedGrowthWordSequence {

  /** Construct the sequence. */
  public A211557() {
    super(Rule.UNRESTRICTED, 4);
  }
}
