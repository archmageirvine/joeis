package irvine.oeis.a238;

import irvine.math.partition.RestrictedPartitionCoefficient;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A238634 Number of partitions of 7^n into parts that are at most 7.
 * @author Gregory Morse
 */
public class A238634 extends LambdaSequence {

  /** Construct the sequence. */
  public A238634() {
    super(0, n -> RestrictedPartitionCoefficient.count(Z.valueOf(7).pow(Math.toIntExact(n)), 7));
  }
}
