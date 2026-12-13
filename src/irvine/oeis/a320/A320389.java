package irvine.oeis.a320;

import irvine.factor.util.FactorUtils;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A320389 Product_i prime(i)^e(i), where e are the nonzero exponents in the prime factorization of n, sorted in increasing order.
 * @author Gregory Morse
 */
public class A320389 extends LambdaSequence {

  private static Z increasing(final long n) {
    final int[] exponents = FactorUtils.sortedPrimeSignature(Z.valueOf(n));
    for (int k = 0, j = exponents.length - 1; k < j; ++k, --j) {
      final int t = exponents[k];
      exponents[k] = exponents[j];
      exponents[j] = t;
    }
    return FactorUtils.signatureToZ(exponents);
  }

  /** Construct the sequence. */
  public A320389() {
    super(1, A320389::increasing);
  }
}
