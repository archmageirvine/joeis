package irvine.oeis.a363;

import irvine.math.partition.IntegerPartition;
import irvine.oeis.PartitionStatisticsSequence;

/**
 * A363220
 * @author Gregory Morse
 */
public class A363220 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A363220() {
    super(1, false, p -> median2(p) == median2(IntegerPartition.dual(p)));
  }
}
