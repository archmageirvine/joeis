package irvine.oeis.a266;

import irvine.oeis.LambdaSequence;
import irvine.oeis.PartitionMultiplicityProducts;

/**
 * A266689 Number of partitions of n with product of multiplicities of parts equal to 6.
 * @author Gregory Morse
 */
public class A266689 extends LambdaSequence {

  /** Construct the sequence. */
  public A266689() {
    super(0, new PartitionMultiplicityProducts(6)::a);
  }
}
