package irvine.oeis.a352;

import irvine.math.partition.IntegerPartition;
import irvine.oeis.HeinzPartitionSequence;

/**
 * A352873 Heinz numbers of integer partitions with nonnegative crank, counted by A064428.
 * @author Gregory Morse
 */
public class A352873 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A352873() {
    super(true, p -> IntegerPartition.crank(p) >= 0);
  }
}
