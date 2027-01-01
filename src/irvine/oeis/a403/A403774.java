package irvine.oeis.a403;

import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;
import irvine.oeis.HeinzPartitionSequence;

/**
 * A403774 Heinz numbers of integer partitions with smaller sum than number of distinct permutations.
 * @author Gregory Morse
 */
public class A403774 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A403774() {
    super(true, p -> IntegerPartition.multiplicity(p).compareTo(Z.valueOf(sum(p))) > 0);
  }
}
