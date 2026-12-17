package irvine.oeis.a363;

import irvine.math.partition.PartitionUtils;
import irvine.oeis.PartitionStatisticsSequence;

/**
 * A363226 Number of strict integer partitions of n containing some three possibly equal parts (a,b,c) such that a + b = c. A variation of sum-full strict partitions.
 * @author Gregory Morse
 */
public class A363226 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A363226() {
    super(0, false, p -> {
      if (!strict(p)) {
        return false;
      }
      for (int j = 0; j < p.length; ++j) {
        for (int k = j; k < p.length; ++k) {
          if (PartitionUtils.isPart(p, p[j] + p[k])) {
            return true;
          }
        }
      }
      return false;
    });
  }
}
