package irvine.oeis.a211;

import irvine.oeis.RestrictedGrowthWordSequence;
import irvine.oeis.RestrictedGrowthWordSequence.Rule;

/**
 * A211836 T(n,k)=Number of nonnegative integer arrays of length n+k+1 with new values 0 upwards introduced in order, no three adjacent elements equal, and containing the value k+1.
 * order, no three adjacent elements equal, and containing the value k+1.
 * @author Gregory Morse
 */
public class A211836 extends RestrictedGrowthWordSequence {

  /** Construct the sequence. */
  public A211836() {
    super(Rule.NO_EQUAL_TRIPLE, 0);
  }
}
