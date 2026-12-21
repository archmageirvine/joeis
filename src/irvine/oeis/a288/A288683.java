package irvine.oeis.a288;

import irvine.oeis.LambdaSequence;
import irvine.oeis.base.DyckPathPeakLevels;

/**
 * A288683 Number of Dyck paths of semilength n such that no positive level has fewer than seven peaks.
 * @author Gregory Morse
 */
public class A288683 extends LambdaSequence {

  /** Construct the sequence. */
  public A288683() {
    super(0, new DyckPathPeakLevels(7, k -> k >= 7)::count);
  }
}
