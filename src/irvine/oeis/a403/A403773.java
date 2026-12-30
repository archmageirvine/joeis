package irvine.oeis.a403;

import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A403773 Number of integer partitions of n with more than n distinct permutations.
 * @author Gregory Morse
 */
public class A403773 extends LambdaSequence {

  /** Construct the sequence. */
  public A403773() {
    super(0, n -> IntegerPartition.count(n.intValue(), p -> IntegerPartition.multiplicity(p).compareTo(Z.valueOf(n)) > 0));
  }
}
