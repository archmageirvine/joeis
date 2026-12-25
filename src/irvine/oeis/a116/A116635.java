package irvine.oeis.a116;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A116635 Number of parts that are multiples of 3 in all partitions of n.
 * @author Gregory Morse
 */
public class A116635 extends LambdaSequence {

  /** Construct the sequence. */
  public A116635() {
    super(0, A116635::compute);
  }

  private static Z compute(final long n) {
    Z total = Z.ZERO;
    for (long k = 1; k <= n / 3; ++k) {
      total = total.add(Functions.PARTITIONS.z(n - 3 * k).multiply(Functions.SIGMA0.l(k)));
    }
    return total;
  }
}
