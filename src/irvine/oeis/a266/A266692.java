package irvine.oeis.a266;

import irvine.oeis.LambdaSequence;
import irvine.oeis.PartitionMultiplicityProducts;

/**
 * A266692 Number of partitions of n with product of multiplicities of parts equal to 9.
 * @author Gregory Morse
 */
public class A266692 extends LambdaSequence {

  /** Construct the sequence. */
  public A266692() {
    super(0, new PartitionMultiplicityProducts(9)::a);
  }
}
