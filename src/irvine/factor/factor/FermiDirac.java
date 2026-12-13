package irvine.factor.factor;

import java.util.NavigableSet;
import java.util.TreeSet;

import irvine.factor.prime.Puma;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;

/**
 * Factorization into distinct prime powers with power-of-two exponents.
 * @author Gregory Morse
 */
public final class FermiDirac {

  private FermiDirac() {
  }

  /**
   * Return the Fermi-Dirac factors of a positive integer in increasing order.
   * @param n integer to factor
   * @return the factors
   */
  public static NavigableSet<Z> factors(final Z n) {
    final FactorSequence fs = Jaguar.factor(n);
    final NavigableSet<Z> factors = new TreeSet<>();
    for (final Z p : fs.toZArray()) {
      int e = fs.getExponent(p);
      Z power = p;
      while (e != 0) {
        if ((e & 1) != 0) {
          factors.add(power);
        }
        e >>>= 1;
        if (e != 0) {
          power = power.square();
        }
      }
    }
    return factors;
  }

  /**
   * Count Fermi-Dirac primes not exceeding the given bound.
   * @param n inclusive upper bound
   * @return the count
   */
  public static long count(final Z n) {
    long count = 0;
    // Each exponent 1, 2, 4, ... contributes the primes up to the corresponding root.
    for (Z bound = n; bound.compareTo(Z.TWO) >= 0; bound = bound.sqrt()) {
      count = Math.addExact(count, Puma.primePi(bound));
    }
    return count;
  }

  /**
   * Encode the factorization as a bit set in increasing order of Fermi-Dirac primes.
   * @param n integer to factor
   * @return the encoding
   */
  public static Z encode(final Z n) {
    Z res = Z.ZERO;
    for (final Z factor : factors(n)) {
      res = res.setBit(Math.toIntExact(count(factor) - 1));
    }
    return res;
  }
}
