package irvine.oeis.a342;

import irvine.math.partition.IntegerPartition;
import irvine.oeis.HeinzPartitionSequence;

/**
 * A342192 Heinz numbers of partitions of crank 0.
 * @author Gregory Morse
 */
public class A342192 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A342192() {
    super(false, p -> IntegerPartition.crank(p) == 0);
  }
}
