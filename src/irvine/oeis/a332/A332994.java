package irvine.oeis.a332;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A332994 a(1) = 1, for n &gt; 1, a(n) = n + a(A052126(n)).
 * @author Gregory Morse
 */
public class A332994 extends CachedSequence {

  /** Construct the sequence. */
  public A332994() {
    super(1, n -> chainSum(n, Jaguar.factor(n), false));
  }

  /**
   * Sum the divisors visited by successively removing prime factors in one order.
   * @param n starting integer
   * @param fs its prime factorization
   * @param ascending whether to remove the smallest remaining factor first
   * @return the sum of the divisor chain, including n and 1
   */
  public static Z chainSum(final Z n, final FactorSequence fs, final boolean ascending) {
    final Z[] primes = fs.toZArray();
    Z quotient = n;
    Z sum = n;
    for (int j = 0; j < primes.length; ++j) {
      final Z p = primes[ascending ? j : primes.length - 1 - j];
      for (int k = fs.getExponent(p); k > 0; --k) {
        quotient = quotient.divide(p);
        sum = sum.add(quotient);
      }
    }
    return sum;
  }
}
