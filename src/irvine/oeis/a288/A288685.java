package irvine.oeis.a288;

import irvine.oeis.LambdaSequence;
import irvine.oeis.base.DyckPathPeakLevels;

/**
 * A288685 Number of Dyck paths of semilength n such that no positive level has fewer than nine peaks.
 * @author Gregory Morse
 */
public class A288685 extends LambdaSequence {

  /** Construct the sequence. */
  public A288685() {
    super(0, new DyckPathPeakLevels(9, k -> k >= 9)::count);
  }
}
