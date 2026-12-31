package irvine.oeis.a402;

import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;
import irvine.oeis.HeinzPartitionSequence;

/**
 * A402792 allocated for Gus Wiseman.
 * @author Gregory Morse
 */
public class A402792 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A402792() {
    super(true, p -> IntegerPartition.multiplicity(p).compareTo(Z.valueOf(sum(p))) >= 0);
  }
}
