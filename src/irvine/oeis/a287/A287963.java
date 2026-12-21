package irvine.oeis.a287;

import irvine.oeis.LambdaSequence;
import irvine.oeis.base.DyckPathPeakLevels;

/**
 * A287963 Number of Dyck paths of semilength n such that each positive level up to the highest nonempty level has one or two peaks.
 * @author Gregory Morse
 */
public class A287963 extends LambdaSequence {

  /** Construct the sequence. */
  public A287963() {
    super(0, new DyckPathPeakLevels(1, k -> k == 1 || k == 2)::count);
  }
}
