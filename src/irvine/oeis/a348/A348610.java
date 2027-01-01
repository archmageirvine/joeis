package irvine.oeis.a348;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A348610 Number of alternating ordered factorizations of n.
 * @author Gregory Morse
 */
public class A348610 extends LambdaSequence {

  private static Z count(final long n, final long last, final int direction, final boolean weak, final boolean primes) {
    if (n == 1) {
      return Z.ONE;
    }
    Z sum = Z.ZERO;
    for (final Z d : Jaguar.factor(n).divisors()) {
      if (!d.isOne() && (!primes || d.isProbablePrime())) {
        final long k = d.longValueExact();
        final int cmp = Long.compare(k, last);
        if (last == 0 || (cmp == 0 ? weak : cmp == direction)) {
          sum = sum.add(count(n / k, k, -direction, weak, primes));
        }
      }
    }
    return sum;
  }

  /**
   * Count alternating factorizations, allowing either initial direction.
   * @param n number to factor
   * @param weak allow equal neighbors
   * @param primes restrict factors to primes
   * @return count
   */
  public static Z alternating(final long n, final boolean weak, final boolean primes) {
    if (n == 1) {
      return Z.ONE;
    }
    // Both initial directions count exactly the constant lists twice.
    final Z both = count(n, 0, 1, weak, primes).add(count(n, 0, -1, weak, primes));
    if (primes) {
      return both.subtract((weak ? Predicates.PRIME_POWER : Predicates.PRIME).is(n) ? 1 : 0);
    }
    if (!weak) {
      return both.subtract(1);
    }
    int g = 0;
    final FactorSequence fs = Jaguar.factor(n);
    for (final Z p : fs.toZArray()) {
      g = Functions.GCD.i(g, fs.getExponent(p));
    }
    return both.subtract(Functions.SIGMA0.z(g));
  }

  /** Construct the sequence. */
  public A348610() {
    super(1, n -> alternating(n, false, false));
  }
}
