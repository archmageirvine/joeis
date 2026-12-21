package irvine.oeis.a288;

import irvine.oeis.LambdaSequence;
import irvine.oeis.base.DyckPathPeakLevels;

/**
 * A288682 Number of Dyck paths of semilength n such that no positive level has fewer than six peaks.
 * @author Gregory Morse
 */
public class A288682 extends LambdaSequence {

  /** Construct the sequence. */
  public A288682() {
    super(0, new DyckPathPeakLevels(6, k -> k >= 6)::count);
  }
}
