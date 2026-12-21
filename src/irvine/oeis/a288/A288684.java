package irvine.oeis.a288;

import irvine.oeis.LambdaSequence;
import irvine.oeis.base.DyckPathPeakLevels;

/**
 * A288684 Number of Dyck paths of semilength n such that no positive level has fewer than eight peaks.
 * @author Gregory Morse
 */
public class A288684 extends LambdaSequence {

  /** Construct the sequence. */
  public A288684() {
    super(0, new DyckPathPeakLevels(8, k -> k >= 8)::count);
  }
}
