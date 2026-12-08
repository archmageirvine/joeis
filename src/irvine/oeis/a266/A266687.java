package irvine.oeis.a266;

import irvine.oeis.LambdaSequence;
import irvine.oeis.PartitionMultiplicityProducts;

/**
 * A266687 Number of partitions of n with product of multiplicities of parts equal to 4.
 * @author Gregory Morse
 */
public class A266687 extends LambdaSequence {

  /** Construct the sequence. */
  public A266687() {
    super(0, new PartitionMultiplicityProducts(4)::a);
  }
}
