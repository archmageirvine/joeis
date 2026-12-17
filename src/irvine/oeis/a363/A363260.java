package irvine.oeis.a363;

import irvine.math.partition.PartitionUtils;
import irvine.oeis.PartitionStatisticsSequence;

/**
 * A363260 Number of integer partitions of n with parts disjoint from first differences of parts, meaning no part is the difference of two consecutive parts.
 * @author Gregory Morse
 */
public class A363260 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A363260() {
    super(0, true, p -> {
      for (int j = 1; j < p.length; ++j) {
        if (PartitionUtils.isPart(p, p[j - 1] - p[j])) {
          return false;
        }
      }
      return true;
    });
  }
}
