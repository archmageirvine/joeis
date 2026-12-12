package irvine.oeis.a238;

import irvine.math.partition.RestrictedPartitionCoefficient;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A238001 Number of partitions of n^n into parts that are at most n with at least one part of each size.
 * @author Gregory Morse
 */
public class A238001 extends LambdaSequence {

  /** Construct the sequence. */
  public A238001() {
    super(0, n -> RestrictedPartitionCoefficient.count(Z.valueOf(n).pow(Math.toIntExact(n)).subtract(n * (n + 1) / 2), Math.toIntExact(n)));
  }
}
