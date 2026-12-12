package irvine.oeis.a347;

import irvine.math.partition.RestrictedPartitionCoefficient;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A347606 Number of partitions of n^n into exactly n parts.
 * @author Gregory Morse
 */
public class A347606 extends LambdaSequence {

  /** Construct the sequence. */
  public A347606() {
    super(0, n -> RestrictedPartitionCoefficient.count(Z.valueOf(n).pow(Math.toIntExact(n)).subtract(n), Math.toIntExact(n)));
  }
}
