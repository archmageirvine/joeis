package irvine.oeis.a379;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.partition.RadixPartitions;

/**
 * A379957 Number of partitions of n where the smallest part is a divisor d &gt; 1 of n, and the other parts are positive powers of that divisor.
 * @author Gregory Morse
 */
public class A379957 extends LambdaSequence {

  /** Construct the sequence. */
  public A379957() {
    super(1, n -> {
      Z sum = Z.ZERO;
      for (final Z d : Jaguar.factor(n).divisors()) {
        if (!d.isOne()) {
          sum = sum.add(RadixPartitions.count(Z.valueOf(n).divide(d).subtract(1), d.intValueExact()));
        }
      }
      return sum;
    });
  }
}
