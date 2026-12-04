package irvine.oeis.a211;

import irvine.oeis.RestrictedGrowthWordSequence;
import irvine.oeis.RestrictedGrowthWordSequence.Rule;

/**
 * A211849 T(n,k)=Number of nonnegative integer arrays of length n+2k+1 with new values 0 upwards introduced in order, no three adjacent elements all unequal, and containing the value k+1.
 * order, no three adjacent elements all unequal, and containing the value k+1.
 * @author Gregory Morse
 */
public class A211849 extends RestrictedGrowthWordSequence {

  /** Construct the sequence. */
  public A211849() {
    super(Rule.NO_DISTINCT_TRIPLE, 0);
  }
}
