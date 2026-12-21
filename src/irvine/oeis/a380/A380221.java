package irvine.oeis.a380;

import irvine.math.function.Functions;
import irvine.math.partition.DistinctPartsPartition;
import irvine.oeis.LambdaSequence;

/**
 * A380221 Number of strict integer partitions of n containing 1 whose product of parts is a multiple of n.
 * @author Gregory Morse
 */
public class A380221 extends LambdaSequence {

  /** Construct the sequence. */
  public A380221() {
    super(1, n -> DistinctPartsPartition.count(Math.toIntExact(n), p -> p[p.length - 1] == 1 && Functions.PRODUCT.z(p).mod(n) == 0));
  }
}
