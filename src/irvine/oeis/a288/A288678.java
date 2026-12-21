package irvine.oeis.a288;

import irvine.oeis.LambdaSequence;
import irvine.oeis.base.DyckPathPeakLevels;

/**
 * A288678 Number of Dyck paths of semilength n such that no positive level has fewer than two peaks.
 * @author Gregory Morse
 */
public class A288678 extends LambdaSequence {

  /** Construct the sequence. */
  public A288678() {
    super(0, new DyckPathPeakLevels(2, k -> k >= 2)::count);
  }
}
