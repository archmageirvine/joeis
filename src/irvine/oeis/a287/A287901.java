package irvine.oeis.a287;

import irvine.oeis.LambdaSequence;
import irvine.oeis.base.DyckPathPeakLevels;

/**
 * A287901 Number of Dyck paths of semilength n such that each positive level up to the highest nonempty level has at least one peak.
 * @author Gregory Morse
 */
public class A287901 extends LambdaSequence {

  /** Construct the sequence. */
  public A287901() {
    super(0, new DyckPathPeakLevels(1, k -> k >= 1)::count);
  }
}
