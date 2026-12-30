package irvine.oeis.a304;

import irvine.math.function.Functions;
import irvine.math.partition.RestrictedPartitionCoefficient;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A304208 Number of partitions of n^3 into exactly n distinct parts.
 * @author Gregory Morse
 */
public class A304208 extends LambdaSequence {

  /** Construct the sequence. */
  public A304208() {
    super(0, n -> RestrictedPartitionCoefficient.count(Z.valueOf(n).pow(3).subtract(Functions.TRIANGULAR.z(n)), Math.toIntExact(n)));
  }
}
