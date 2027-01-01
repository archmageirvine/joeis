package irvine.oeis.a402;

import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;
import irvine.oeis.HeinzPartitionSequence;

/**
 * A402792 Heinz numbers of integer partitions whose number of distinct permutations is greater than or equal to the sum of their parts.
 * @author Gregory Morse
 */
public class A402792 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A402792() {
    super(true, p -> IntegerPartition.multiplicity(p).compareTo(Z.valueOf(sum(p))) >= 0);
  }
}
