package irvine.oeis.a345;

import irvine.math.partition.IntegerPartition;
import irvine.oeis.PartitionStatisticsSequence;

/**
 * A345196 Number of integer partitions of n with reverse-alternating sum equal to the reverse-alternating sum of their conjugate.
 * @author Gregory Morse
 */
public class A345196 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A345196() {
    super(0, true, p -> {
      final int[] dual = IntegerPartition.dual(p);
      return alternating(p) == (((p.length ^ dual.length) & 1) == 0 ? alternating(dual) : -alternating(dual));
    });
  }
}
