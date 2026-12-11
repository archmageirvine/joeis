package irvine.oeis.a238;

import irvine.math.partition.RestrictedPartitionCoefficient;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A238635 Number of partitions of 8^n into parts that are at most 8.
 * @author Gregory Morse
 */
public class A238635 extends LambdaSequence {

  /** Construct the sequence. */
  public A238635() {
    super(0, n -> RestrictedPartitionCoefficient.count(Z.valueOf(8).pow(Math.toIntExact(n)), 8));
  }
}
