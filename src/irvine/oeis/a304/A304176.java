package irvine.oeis.a304;

import irvine.math.partition.RestrictedPartitionCoefficient;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A304176 Number of partitions of n^3 into exactly n parts.
 * @author Gregory Morse
 */
public class A304176 extends LambdaSequence {

  /** Construct the sequence. */
  public A304176() {
    super(0, n -> RestrictedPartitionCoefficient.count(Z.valueOf(n).pow(3).subtract(n), Math.toIntExact(n)));
  }
}
