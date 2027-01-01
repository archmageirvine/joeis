package irvine.oeis.a363;

import irvine.math.partition.PartitionUtils;
import irvine.oeis.PartitionStatisticsSequence;

/**
 * A363225 Number of integer partitions of n containing three parts (a,b,c) (repeats allowed) such that a + b = c. A variation of sum-full partitions.
 * @author Gregory Morse
 */
public class A363225 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A363225() {
    super(0, false, p -> {
      for (int i = 1; i < p.length; ++i) {
        for (int j = i; j < p.length; ++j) {
          if (PartitionUtils.isPart(p, p[i] + p[j])) {
            return true;
          }
        }
      }
      return false;
    });
  }
}
