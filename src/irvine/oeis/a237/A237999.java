package irvine.oeis.a237;

import irvine.math.partition.RestrictedPartitionCoefficient;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A237999 Number of partitions of 2^n into parts that are at most n with at least one part of each size.
 * @author Gregory Morse
 */
public class A237999 extends LambdaSequence {

  /** Construct the sequence. */
  public A237999() {
    super(0, n -> RestrictedPartitionCoefficient.count(Z.valueOf(2).pow(Math.toIntExact(n)).subtract(n * (n + 1) / 2), Math.toIntExact(n)));
  }
}
