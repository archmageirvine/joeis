package irvine.oeis.a326;

import irvine.math.function.Functions;
import irvine.math.partition.DistinctPartsPartition;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A326625 Number of strict integer partitions of n whose geometric mean is an integer.
 * @author Gregory Morse
 */
public class A326625 extends LambdaSequence {

  /** Construct the sequence. */
  public A326625() {
    super(0, n -> n == 0 ? Z.ZERO : DistinctPartsPartition.count(Math.toIntExact(n), p -> Functions.PRODUCT.z(p).root(p.length).auxiliary() == 1));
  }
}
