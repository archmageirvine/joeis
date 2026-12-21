package irvine.oeis.a380;

import irvine.math.function.Functions;
import irvine.math.partition.DistinctPartsPartition;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A380343 Number of strict integer partitions of n whose product of parts is a multiple of n + 1.
 * @author Gregory Morse
 */
public class A380343 extends LambdaSequence {

  /** Construct the sequence. */
  public A380343() {
    super(0, n -> n == 0 ? Z.ONE : DistinctPartsPartition.count(Math.toIntExact(n), p -> Functions.PRODUCT.z(p).mod(n + 1) == 0));
  }
}
