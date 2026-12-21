package irvine.oeis.a365;

import irvine.math.partition.DistinctPartsPartition;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A365831 Number of incomplete strict integer partitions of n, meaning not every number from 0 to n is the sum of some submultiset.
 * @author Gregory Morse
 */
public class A365831 extends LambdaSequence {

  /** Construct the sequence. */
  public A365831() {
    super(0, n -> n == 0 ? Z.ZERO : DistinctPartsPartition.count(Math.toIntExact(n), p -> {
      long sum = 0;
      for (int j = p.length - 1; j >= 0; --j) {
        if (p[j] > sum + 1) {
          return true;
        }
        sum += p[j];
      }
      return false;
    }));
  }
}
