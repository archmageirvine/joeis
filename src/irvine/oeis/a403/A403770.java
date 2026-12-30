package irvine.oeis.a403;

import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;
import irvine.oeis.HeinzPartitionSequence;

/**
 * A403770 Heinz numbers of integer partitions where the sum of parts is the same as the number of distinct permutations.
 * @author Gregory Morse
 */
public class A403770 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A403770() {
    super(false, p -> IntegerPartition.multiplicity(p).compareTo(Z.valueOf(sum(p))) == 0);
  }
}
