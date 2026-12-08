package irvine.oeis.a266;

import irvine.oeis.LambdaSequence;
import irvine.oeis.PartitionMultiplicityProducts;

/**
 * A266688 Number of partitions of n with product of multiplicities of parts equal to 5.
 * @author Gregory Morse
 */
public class A266688 extends LambdaSequence {

  /** Construct the sequence. */
  public A266688() {
    super(0, new PartitionMultiplicityProducts(5)::a);
  }
}
