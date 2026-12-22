package irvine.oeis.a325;

import irvine.oeis.FerrersStatistics;
import irvine.oeis.FerrersStatistics.Mode;
import irvine.oeis.LambdaSequence;

/**
 * A325190 Number of integer partitions of n whose Young diagram has last part of its origin-to-boundary partition equal to 2.
 * @author Gregory Morse
 */
public class A325190 extends LambdaSequence {

  /** Construct the sequence. */
  public A325190() {
    super(0, n -> FerrersStatistics.total(Math.toIntExact(n), Mode.TWO_FARTHEST));
  }
}
