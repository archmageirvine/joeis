package irvine.oeis.a266;

import irvine.oeis.LambdaSequence;
import irvine.oeis.PartitionMultiplicityProducts;

/**
 * A266693 Number of partitions of n with product of multiplicities of parts equal to 10.
 * @author Gregory Morse
 */
public class A266693 extends LambdaSequence {

  /** Construct the sequence. */
  public A266693() {
    super(0, new PartitionMultiplicityProducts(10)::a);
  }
}
