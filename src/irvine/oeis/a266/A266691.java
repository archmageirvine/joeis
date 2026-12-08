package irvine.oeis.a266;

import irvine.oeis.LambdaSequence;
import irvine.oeis.PartitionMultiplicityProducts;

/**
 * A266691 Number of partitions of n with product of multiplicities of parts equal to 8.
 * @author Gregory Morse
 */
public class A266691 extends LambdaSequence {

  /** Construct the sequence. */
  public A266691() {
    super(0, new PartitionMultiplicityProducts(8)::a);
  }
}
