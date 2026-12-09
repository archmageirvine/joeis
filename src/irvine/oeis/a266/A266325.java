package irvine.oeis.a266;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.PartitionMultiplicityProducts;

/**
 * A266325 Smallest integer m such that there is a partition of m with product of multiplicities of parts equal to n.
 * n.
 * @author Gregory Morse
 */
public class A266325 extends LambdaSequence {

  /** Construct the sequence. */
  public A266325() {
    super(1, n -> PartitionMultiplicityProducts.minimum(Z.valueOf(n)));
  }
}
