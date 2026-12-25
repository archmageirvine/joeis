package irvine.oeis.a089;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.triangle.PartitionPartCounts;

/**
 * A089251 Number of elements e in all partitions of n such that e divides n.
 * @author Gregory Morse
 */
public class A089251 extends LambdaSequence {

  /** Construct the sequence. */
  public A089251() {
    super(1, A089251::count);
  }

  private static Z count(final long n) {
    Z total = Z.ZERO;
    for (final Z d : Jaguar.factor(n).divisors()) {
      total = total.add(PartitionPartCounts.count(Math.toIntExact(n), d.intValueExact()));
    }
    return total;
  }
}
