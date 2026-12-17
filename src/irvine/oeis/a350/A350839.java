package irvine.oeis.a350;

import irvine.math.partition.IntegerPartition;
import irvine.math.partition.PartitionUtils;
import irvine.oeis.PartitionStatisticsSequence;

/**
 * A350839 Number of integer partitions of n with a difference &lt; -1 and a conjugate difference &lt; -1.
 * @author Gregory Morse
 */
public class A350839 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A350839() {
    super(0, false, p -> PartitionUtils.maxDiff(p) > 1 && PartitionUtils.maxDiff(IntegerPartition.dual(p)) > 1);
  }
}
