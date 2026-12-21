package irvine.oeis.a340;

import irvine.math.function.Functions;
import irvine.math.partition.DistinctPartsPartition;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A340829 Number of strict integer partitions of n whose Heinz number (product of primes of parts) is divisible by n.
 * @author Gregory Morse
 */
public class A340829 extends LambdaSequence {

  /** Construct the sequence. */
  public A340829() {
    super(1, n -> DistinctPartsPartition.count(Math.toIntExact(n), p -> {
      Z heinz = Z.ONE;
      for (final int part : p) {
        heinz = heinz.multiply(Functions.PRIME.z(part));
      }
      return heinz.mod(n) == 0;
    }));
  }
}
