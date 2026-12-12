package irvine.math.group;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import irvine.factor.factor.Jaguar;
import irvine.factor.prime.Fast;
import irvine.factor.util.FactorSequence;
import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * Finite inverse images of Carmichael's reduced totient.
 * @author Gregory Morse
 */
public final class ReducedTotientInverse {

  private static final Fast PRIME = new Fast();

  private ReducedTotientInverse() {
  }

  private static int twoExponent(final FactorSequence factors) {
    final int exponent = factors.getExponent(Z.TWO);
    return exponent == 0 ? 1 : exponent + 2;
  }

  private static List<Z> oddPrimes(final FactorSequence factors) {
    final List<Z> primes = new ArrayList<>();
    for (final Z d : factors.divisors()) {
      if (d.isEven()) {
        final Z p = d.add(1);
        if (PRIME.isPrime(p)) {
          primes.add(p);
        }
      }
    }
    return primes;
  }

  private static Z countDividing(final Z exponent) {
    final FactorSequence factors = Jaguar.factor(exponent);
    Z count = Z.valueOf(twoExponent(factors) + 1);
    for (final Z p : oddPrimes(factors)) {
      count = count.multiply(factors.getExponent(p) + 2L);
    }
    return count;
  }

  /**
   * Find the smallest modulus whose unit group has the specified exponent.
   * @param exponent positive exponent
   * @return smallest modulus or zero if none exists
   */
  public static Z smallest(final Z exponent) {
    final FactorSequence factors = Jaguar.factor(exponent);
    Map<Z, Z> minima = new HashMap<>();
    minima.put(Z.ONE, Z.ONE);
    for (int e = 1; e <= factors.getExponent(Z.TWO); ++e) {
      minima.put(Z.ONE.shiftLeft(e), Z.ONE.shiftLeft(e == 1 ? 2 : e + 2));
    }
    // At each prime choose no factor or exactly one of its powers.
    // Of choices with the same lcm only the least product can matter.
    for (final Z p : oddPrimes(factors)) {
      final Map<Z, Z> next = new HashMap<>(minima);
      Z order = p.subtract(1);
      Z power = p;
      final int max = factors.getExponent(p);
      for (int e = 0; e <= max; ++e) {
        for (final Map.Entry<Z, Z> entry : minima.entrySet()) {
          next.merge(entry.getKey().lcm(order), entry.getValue().multiply(power), Z::min);
        }
        order = order.multiply(p);
        power = power.multiply(p);
      }
      minima = next;
    }
    return minima.getOrDefault(exponent, Z.ZERO);
  }

  /**
   * Count moduli whose unit group has the specified exponent.
   * @param exponent positive exponent
   * @return number of moduli
   */
  public static Z count(final Z exponent) {
    // Invert the sum over divisors of the exact exponent.
    Z sum = Z.ZERO;
    for (final Z d : Jaguar.factor(exponent).divisors()) {
      final int mu = Functions.MOBIUS.i(d);
      if (mu != 0) {
        final Z count = countDividing(exponent.divide(d));
        sum = mu == 1 ? sum.add(count) : sum.subtract(count);
      }
    }
    return sum;
  }

  /**
   * Find the largest modulus whose unit group has the specified exponent.
   * @param exponent positive exponent
   * @return largest modulus or zero if none exists
   */
  public static Z largest(final Z exponent) {
    final FactorSequence factors = Jaguar.factor(exponent);
    Z modulus = Z.ONE.shiftLeft(twoExponent(factors));
    Z lcm = Z.ONE.shiftLeft(factors.getExponent(Z.TWO));
    for (final Z p : oddPrimes(factors)) {
      final Z power = p.pow(factors.getExponent(p));
      modulus = modulus.multiply(power).multiply(p);
      lcm = lcm.lcm(power.multiply(p.subtract(1)));
    }
    return lcm.equals(exponent) ? modulus : Z.ZERO;
  }
}
