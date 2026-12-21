package irvine.oeis.a379;

import irvine.math.function.Functions;
import irvine.math.partition.DistinctPartsPartition;
import irvine.oeis.LambdaSequence;

/**
 * A379735 Number of strict integer partitions of n into parts &gt; 1 whose product is a multiple of n.
 * @author Gregory Morse
 */
public class A379735 extends LambdaSequence {

  /** Construct the sequence. */
  public A379735() {
    super(1, n -> DistinctPartsPartition.count(Math.toIntExact(n), p -> p[p.length - 1] > 1 && Functions.PRODUCT.z(p).mod(n) == 0));
  }
}
