package irvine.oeis.a237;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.PartitionGapStatistics;
import irvine.oeis.PartitionGapStatistics.Gaps;
import irvine.oeis.PartitionGapStatistics.Weight;

/**
 * A237665 Number of partitions of n such that the distinct terms arranged in increasing order form a string of two or more consecutive integers.
 * or more consecutive integers.
 * @author Gregory Morse
 */
public class A237665 extends LambdaSequence {

  /** Construct the sequence. */
  public A237665() {
    this(new PartitionGapStatistics(Gaps.FLAT, Weight.COUNT, 1, 1));
  }

  private A237665(final PartitionGapStatistics stats) {
    super(0, n -> n == 0 ? Z.ZERO : stats.a(n).subtract(Functions.SIGMA0.z(n)));
  }
}
