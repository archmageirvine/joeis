package irvine.oeis.a352;

import irvine.math.partition.IntegerPartition;
import irvine.oeis.HeinzPartitionSequence;

/**
 * A352874 Heinz numbers of integer partitions with positive crank, counted by A001522.
 * @author Gregory Morse
 */
public class A352874 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A352874() {
    super(false, p -> IntegerPartition.crank(p) > 0);
  }
}
