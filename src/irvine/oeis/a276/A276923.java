package irvine.oeis.a276;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A276923 Number of ordered set partitions of [2n] where the maximal block size equals n.
 * @author Gregory Morse
 */
public class A276923 extends LambdaSequence {

  /** Construct the sequence. */
  public A276923() {
    super(0, A276923::count);
  }

  private static Z count(final long n) {
    if (n == 0) {
      return Z.ONE;
    }
    // Insert the chosen size-n block in an ordered partition of the
    // remainder. Remove the extra count for the two-block partitions.
    Z total = Z.NEG_ONE;
    for (long k = 1; k <= n; ++k) {
      total = total.add(Functions.STIRLING2.z(n, k).multiply(Functions.FACTORIAL.z(k + 1)));
    }
    return Binomial.binomial(2 * n, n).multiply(total);
  }
}
