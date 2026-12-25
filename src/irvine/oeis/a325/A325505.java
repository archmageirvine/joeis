package irvine.oeis.a325;

import irvine.math.function.Functions;
import irvine.math.partition.DistinctPartsPartition;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A325505 Heinz number of the set of Heinz numbers of all strict integer partitions of n.
 * @author Gregory Morse
 */
public class A325505 extends LambdaSequence {

  /** Construct the sequence. */
  public A325505() {
    super(0, A325505::heinz);
  }

  private static Z heinz(final long n) {
    if (n == 0) {
      return Z.TWO; // The empty partition has Heinz number 1.
    }
    return DistinctPartsPartition.iterate(Math.toIntExact(n), Z.ONE, (product, p) -> {
      Z index = Z.ONE;
      for (final int part : p) {
        index = index.multiply(Functions.PRIME.z(part));
      }
      return product.multiply(Functions.PRIME.z(index));
    });
  }
}
