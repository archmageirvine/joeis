package irvine.oeis.a237;

import irvine.math.partition.PartitionUtils;
import irvine.oeis.PartitionStatisticsSequence;

/**
 * A237113 Number of partitions of n such that some part is a sum of two other parts.
 * @author Gregory Morse
 */
public class A237113 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A237113() {
    super(0, false, p -> {
      for (int i = 1; i < p.length; ++i) {
        for (int j = i + 1; j < p.length; ++j) {
          if (PartitionUtils.isPart(p, p[i] + p[j])) {
            return true;
          }
        }
      }
      return false;
    });
  }
}
