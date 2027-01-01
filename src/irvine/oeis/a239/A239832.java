package irvine.oeis.a239;

import irvine.math.partition.PartitionUtils;
import irvine.oeis.PartitionStatisticsSequence;

/**
 * A239832 Number of partitions of n having 1 more even part than odd, so that there is an ordering of parts for which the even and odd parts alternate and the first and last terms are even.
 * @author Gregory Morse
 */
public class A239832 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A239832() {
    super(0, false, p -> {
      final int[] counts = PartitionUtils.allEvenOddCounts(p);
      return counts[0] == counts[1] + 1;
    });
  }
}
