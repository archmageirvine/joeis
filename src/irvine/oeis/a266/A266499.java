package irvine.oeis.a266;

import irvine.oeis.LambdaSequence;
import irvine.oeis.PartitionMultiplicityProducts;

/**
 * A266499 Number of partitions of n with product of multiplicities of parts equal to n.
 * @author Gregory Morse
 */
public class A266499 extends LambdaSequence {

  /** Construct the sequence. */
  public A266499() {
    super(0, n -> PartitionMultiplicityProducts.count(Math.toIntExact(n), Math.toIntExact(n)));
  }
}
