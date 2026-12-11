package irvine.oeis;

import java.util.Arrays;
import java.util.Map;
import java.util.TreeMap;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * Multiplicities of the sum of excess and largest prime index over divisors.
 * @author Gregory Morse
 */
public final class PrimeIndexDivisorProfile {

  private PrimeIndexDivisorProfile() {
  }

  /**
   * Count divisors greater than one by the sum of excess and largest prime index.
   * @param n positive integer to factor
   * @return multiplicities keyed by the statistic
   */
  public static Map<Z, Z> of(final Z n) {
    final FactorSequence fs = Jaguar.factor(n);
    final Map<Z, Z> profile = new TreeMap<>();
    Z[] prefix = {Z.ONE};
    for (final Z p : fs.toZArray()) {
      final int exponent = fs.getExponent(p);
      final Z index = Functions.PRIME_PI.z(p);
      final Z[] include = new Z[prefix.length + exponent - 1];
      Arrays.fill(include, Z.ZERO);
      // Selecting p to a positive power creates each excess 0 through e-1 once.
      for (int k = 0; k < prefix.length; ++k) {
        for (int j = 0; j < exponent; ++j) {
          include[k + j] = include[k + j].add(prefix[k]);
        }
      }
      for (int k = 0; k < include.length; ++k) {
        profile.merge(index.add(k), include[k], Z::add);
      }
      // The next prime can extend either kind of divisor: with p or without it.
      for (int k = 0; k < prefix.length; ++k) {
        include[k] = include[k].add(prefix[k]);
      }
      prefix = include;
    }
    return profile;
  }
}
