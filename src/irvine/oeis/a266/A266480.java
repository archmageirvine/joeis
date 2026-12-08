package irvine.oeis.a266;

import irvine.oeis.LambdaSequence;
import irvine.oeis.MaximumPartitionMultiplicityProduct;

/**
 * A266480 Maximal product of multiplicities of parts of a partition of n.
 * @author Gregory Morse
 */
public class A266480 extends LambdaSequence {

  /** Construct the sequence. */
  public A266480() {
    super(0, new MaximumPartitionMultiplicityProduct()::maximum);
  }
}
