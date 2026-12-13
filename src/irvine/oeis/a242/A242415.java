package irvine.oeis.a242;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A242415 Reverse the deltas of indices of distinct primes in the prime factorization of n.
 * @author Gregory Morse
 */
public class A242415 extends LambdaSequence {

  private static Z reverse(final long n, final boolean reverseExponents) {
    final FactorSequence fs = Jaguar.factor(n);
    final Z[] p = fs.toZArray();
    if (p.length == 0) {
      return Z.ONE;
    }
    final long last = Functions.PRIME_PI.l(p[p.length - 1]);
    Z prod = Z.ONE;
    for (int k = 0; k < p.length; ++k) {
      final int j = p.length - 1 - k;
      final long index = last - (j == 0 ? 0 : Functions.PRIME_PI.l(p[j - 1]));
      prod = prod.multiply(Functions.PRIME.z(index).pow(fs.getExponent(p[reverseExponents ? j : k])));
    }
    return prod;
  }

  /** Construct the sequence. */
  public A242415() {
    this(false);
  }

  /**
   * Choose whether to reverse the exponents with the prime-index gaps.
   * @param reverseExponents whether to reverse the exponents
   */
  protected A242415(final boolean reverseExponents) {
    super(1, n -> reverse(n, reverseExponents));
  }
}
