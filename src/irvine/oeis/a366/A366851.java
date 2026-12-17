package irvine.oeis.a366;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.PartitionStatisticRows;

/**
 * A366851 Irregular triangle read by rows where T(n,k) is the number of integer partitions of n such that the sum of primes indexed by all parts greater than one is k.
 * @author Gregory Morse
 */
public class A366851 extends PartitionStatisticRows {

  /** Construct the sequence. */
  public A366851() {
    super(0, 0, false, p -> {
      Z sum = Z.ZERO;
      for (final int v : p) {
        if (v > 1) {
          sum = sum.add(Functions.PRIME.z(v));
        }
      }
      return sum;
    });
  }
}
