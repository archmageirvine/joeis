package irvine.oeis.a288;

import irvine.oeis.LambdaSequence;
import irvine.oeis.base.DyckPathPeakLevels;

/**
 * A288686 Number of Dyck paths of semilength n such that no positive level has fewer than ten peaks.
 * @author Gregory Morse
 */
public class A288686 extends LambdaSequence {

  /** Construct the sequence. */
  public A288686() {
    super(0, new DyckPathPeakLevels(10, k -> k >= 10)::count);
  }
}
