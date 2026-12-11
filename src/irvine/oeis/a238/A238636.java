package irvine.oeis.a238;

import irvine.math.partition.RestrictedPartitionCoefficient;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A238636 Number of partitions of 9^n into parts that are at most 9.
 * @author Gregory Morse
 */
public class A238636 extends LambdaSequence {

  /** Construct the sequence. */
  public A238636() {
    super(0, n -> RestrictedPartitionCoefficient.count(Z.valueOf(9).pow(Math.toIntExact(n)), 9));
  }
}
