package irvine.oeis.a117;

import irvine.oeis.LambdaSequence;
import irvine.oeis.PartitionGapStatistics;

/**
 * A117277 Number of partitions of n whose consecutive parts differ by 3.
 * @author Gregory Morse
 */
public class A117277 extends LambdaSequence {

  /** Construct the sequence. */
  public A117277() {
    super(1, n -> PartitionGapStatistics.equalGaps(n, 3));
  }
}
