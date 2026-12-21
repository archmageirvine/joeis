package irvine.oeis.a288;

import irvine.oeis.LambdaSequence;
import irvine.oeis.base.DyckPathPeakLevels;

/**
 * A288680 Number of Dyck paths of semilength n such that no positive level has fewer than four peaks.
 * @author Gregory Morse
 */
public class A288680 extends LambdaSequence {

  /** Construct the sequence. */
  public A288680() {
    super(0, new DyckPathPeakLevels(4, k -> k >= 4)::count);
  }
}
