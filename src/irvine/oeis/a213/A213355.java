package irvine.oeis.a213;

import irvine.factor.prime.Fast;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A213355 Smallest prime p whose k-fold digit sum s(s(..s(p)..)) is also prime for all k &lt; n, but whose n-fold digit sum is not prime.
 * @author Georg Fischer
 */
public class A213355 extends CachedSequence {

  // Skip whole decimal blocks whose largest possible digit sum is too small.
  private static Z skip(final Z p, final Z min) {
    Z prefix = p;
    Z power = Z.ONE;
    Z required = min;
    while (Functions.DIGIT_SUM.z(prefix.divide(10)).add(9).compareTo(required) < 0) {
      prefix = prefix.divide(10);
      power = power.multiply(10);
      required = required.subtract(9);
    }
    return prefix.add(1).multiply(power).subtract(1);
  }

  /** Construct the sequence. */
  public A213355() {
    super(1, (self, n) -> {
      // The first digit sum must itself qualify for index n-1.
      final Z min = n.equals(Z.ONE) ? Z.ZERO : self.a(n.subtract(1));
      final Z lower = Z.TEN.pow(min.divide(9)).multiply(min.mod(9) + 1).subtract(1);
      final Fast prime = new Fast();
      for (Z p = prime.nextPrime(lower.subtract(1).max(Z.ONE)); ; p = prime.nextPrime(skip(p, min))) {
        Z s = p;
        for (long j = 1; j <= n.longValueExact(); ++j) {
          s = Functions.DIGIT_SUM.z(s);
          if (!prime.isPrime(s)) {
            if (j == n.longValueExact()) {
              return p;
            }
            break;
          }
        }
      }
    });
  }
}
