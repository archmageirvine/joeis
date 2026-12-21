package irvine.oeis.a288;

import irvine.oeis.LambdaSequence;
import irvine.oeis.base.DyckPathPeakLevels;

/**
 * A288681 Number of Dyck paths of semilength n such that no positive level has fewer than five peaks.
 * @author Gregory Morse
 */
public class A288681 extends LambdaSequence {

  /** Construct the sequence. */
  public A288681() {
    super(0, new DyckPathPeakLevels(5, k -> k >= 5)::count);
  }
}
