package irvine.oeis.a266;

import irvine.oeis.LambdaSequence;
import irvine.oeis.MaximumPartitionMultiplicityProduct;

/**
 * A266871 Number of partitions of n that maximize the product of multiplicities of parts.
 * @author Gregory Morse
 */
public class A266871 extends LambdaSequence {

  /** Construct the sequence. */
  public A266871() {
    super(0, new MaximumPartitionMultiplicityProduct()::count);
  }
}
