package irvine.oeis.a239;

import irvine.math.partition.RestrictedPartitionCoefficient;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A239164 Number of partitions of 5^n into parts that are at most n with at least one part of each size.
 * @author Gregory Morse
 */
public class A239164 extends LambdaSequence {

  /** Construct the sequence. */
  public A239164() {
    super(0, n -> RestrictedPartitionCoefficient.count(Z.valueOf(5).pow(Math.toIntExact(n)).subtract(n * (n + 1) / 2), Math.toIntExact(n)));
  }
}
