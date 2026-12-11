package irvine.oeis.a238;

import irvine.math.partition.RestrictedPartitionCoefficient;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A238637 Number of partitions of 10^n into parts that are at most 10.
 * @author Gregory Morse
 */
public class A238637 extends LambdaSequence {

  /** Construct the sequence. */
  public A238637() {
    super(0, n -> RestrictedPartitionCoefficient.count(Z.valueOf(10).pow(Math.toIntExact(n)), 10));
  }
}
