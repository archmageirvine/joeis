package irvine.oeis.a381;

import irvine.math.partition.PartitionUtils;
import irvine.oeis.PartitionStatisticsSequence;

/**
 * A381544 Number of integer partitions of n not containing more ones than any other part.
 * @author Gregory Morse
 */
public class A381544 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A381544() {
    super(0, false, p -> {
      final int ones = PartitionUtils.count(p, 1);
      for (int i = 0; i < p.length && p[i] > 1; ) {
        final int start = i++;
        while (i < p.length && p[i] == p[start]) {
          ++i;
        }
        if (i - start >= ones) {
          return true;
        }
      }
      return false;
    });
  }
}
