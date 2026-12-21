package irvine.oeis.a326;

import irvine.math.function.Functions;
import irvine.math.partition.DistinctPartsPartition;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A326029 Number of strict integer partitions of n whose mean and geometric mean are both integers.
 * @author Gregory Morse
 */
public class A326029 extends LambdaSequence {

  /** Construct the sequence. */
  public A326029() {
    super(0, n -> n == 0 ? Z.ZERO : DistinctPartsPartition.count(Math.toIntExact(n), p -> n % p.length == 0 && Functions.PRODUCT.z(p).root(p.length).auxiliary() == 1));
  }
}
