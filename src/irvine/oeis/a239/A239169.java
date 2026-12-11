package irvine.oeis.a239;

import irvine.math.partition.RestrictedPartitionCoefficient;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A239169 Number of partitions of 10^n into parts that are at most n with at least one part of each size.
 * @author Gregory Morse
 */
public class A239169 extends LambdaSequence {

  /** Construct the sequence. */
  public A239169() {
    super(0, n -> RestrictedPartitionCoefficient.count(Z.valueOf(10).pow(Math.toIntExact(n)).subtract(n * (n + 1) / 2), Math.toIntExact(n)));
  }
}
