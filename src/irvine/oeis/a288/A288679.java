package irvine.oeis.a288;

import irvine.oeis.LambdaSequence;
import irvine.oeis.base.DyckPathPeakLevels;

/**
 * A288679 Number of Dyck paths of semilength n such that no positive level has fewer than three peaks.
 * @author Gregory Morse
 */
public class A288679 extends LambdaSequence {

  /** Construct the sequence. */
  public A288679() {
    super(0, new DyckPathPeakLevels(3, k -> k >= 3)::count);
  }
}
