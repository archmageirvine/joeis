package irvine.oeis.a266;

import irvine.oeis.LambdaSequence;
import irvine.oeis.PartitionMultiplicityProducts;

/**
 * A266690 Number of partitions of n with product of multiplicities of parts equal to 7.
 * @author Gregory Morse
 */
public class A266690 extends LambdaSequence {

  /** Construct the sequence. */
  public A266690() {
    super(0, new PartitionMultiplicityProducts(7)::a);
  }
}
