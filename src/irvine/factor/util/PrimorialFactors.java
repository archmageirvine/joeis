package irvine.factor.util;

import java.util.ArrayList;
import java.util.List;

import irvine.factor.factor.Jaguar;
import irvine.factor.prime.Fast;
import irvine.math.function.Functions;
import irvine.math.function.PrimorialBase;
import irvine.math.z.Z;

/**
 * Factor and digit calculations for primorial inflation and primorial base.
 * @author Gregory Morse
 */
public final class PrimorialFactors {

  private PrimorialFactors() { }

  /**
   * Distinct exponents of the primorial inflation, in decreasing order.
   * @param n positive integer
   * @return the successive positive suffix sums of its prime exponents
   */
  public static long[] inflatedExponents(final Z n) {
    final FactorSequence fs = Jaguar.factor(n);
    final Z[] primes = fs.toZArray();
    final long[] exponents = new long[primes.length];
    long e = fs.bigOmega();
    for (int k = 0; k < exponents.length; ++k) {
      exponents[k] = e;
      e -= fs.getExponent(primes[k]);
    }
    return exponents;
  }

  /**
   * Stabilize primorial inflation by carrying each pair of equal primes
   * to the next prime. A carry preserves the binary value of the
   * exponent vector, whose unique binary expansion is the terminal vector.
   * @param n positive integer
   * @return the stabilized product
   */
  public static Z carryInflation(final Z n) {
    final FactorSequence fs = Jaguar.factor(n);
    final Fast prime = new Fast();
    long e = fs.bigOmega();
    long carry = 0;
    Z result = Z.ONE;
    for (Z p = Z.TWO; e > 0 || carry > 0; p = prime.nextPrime(p)) {
      final long total = e + carry;
      if ((total & 1) != 0) {
        result = result.multiply(p);
      }
      carry = total / 2;
      e -= fs.getExponent(p);
    }
    return result;
  }

  /**
   * Encode the even-position parts of the partition with Heinz number n.
   * @param n Heinz number
   * @return Heinz number of the even bisection
   */
  public static Z evenParts(final Z n) {
    final FactorSequence fs = Jaguar.factor(n);
    long e = fs.bigOmega();
    Z result = Z.ONE;
    for (final Z p : fs.toZArray()) {
      final long next = e - fs.getExponent(p);
      result = result.multiply(p.pow(e / 2 - next / 2));
      e = next;
    }
    return result;
  }

  /**
   * Replace each maximal primorial divisor in turn by its largest prime.
   * @param n positive integer
   * @return the primorial deflation of n
   */
  public static Z deflate(final Z n) {
    final FactorSequence fs = Jaguar.factor(n);
    final Fast prime = new Fast();
    Z p = Z.TWO;
    Z previous = Z.ONE;
    Z result = Z.ONE;
    int exp = 0;
    for (final Z q : fs.toZArray()) {
      if (!q.equals(p)) {
        break;
      }
      final int next = p.equals(Z.TWO) ? fs.getExponent(p) : Math.min(exp, fs.getExponent(p));
      result = result.multiply(previous.pow(Math.max(0, exp - next)));
      exp = next;
      previous = p;
      p = prime.nextPrime(p);
    }
    return result.multiply(previous.pow(exp));
  }

  /**
   * Prime factorization encoded by the primorial digits, without refactoring.
   * @param n nonnegative integer
   * @return the prime factors of A276086(n)
   */
  public static FactorSequence fromDigits(final Z n) {
    final List<Z> digits = PrimorialBase.primorialBaseList(n);
    final FactorSequence factors = new FactorSequence();
    final Fast prime = new Fast();
    Z p = Z.TWO;
    for (int k = digits.size() - 1; k >= 0; --k) {
      final int digit = digits.get(k).intValueExact();
      if (digit != 0) {
        factors.add(p, FactorSequence.PRIME, digit);
      }
      p = prime.nextPrime(p);
    }
    return factors;
  }

  /**
   * Largest primorial that divides the prime product encoded by n.
   * @param n nonnegative integer
   * @return largest dividing primorial
   */
  public static Z dividingPrimorial(final Z n) {
    final List<Z> digits = PrimorialBase.primorialBaseList(n);
    int k = digits.size();
    while (k > 0 && !digits.get(k - 1).isZero()) {
      --k;
    }
    return Functions.PRIMORIAL_COUNT.z(digits.size() - k);
  }

  /**
   * Primorial-base value with the coordinatewise maximum digits of the divisors.
   * @param n positive integer
   * @param proper whether to exclude n itself
   * @return primorial logarithm of the lcm of the encoded divisors
   */
  public static Z divisorDigitMaximum(final Z n, final boolean proper) {
    final List<Z> max = new ArrayList<>();
    for (final Z d : Jaguar.factor(n).divisors()) {
      if (!proper || !d.equals(n)) {
        final List<Z> digits = PrimorialBase.primorialBaseList(d);
        for (int k = 0; k < digits.size(); ++k) {
          final Z v = digits.get(digits.size() - 1 - k);
          if (k == max.size()) {
            max.add(v);
          } else {
            max.set(k, max.get(k).max(v));
          }
        }
      }
    }
    Z result = Z.ZERO;
    for (int k = 0; k < max.size(); ++k) {
      result = result.add(Functions.PRIMORIAL_COUNT.z(k).multiply(max.get(k)));
    }
    return result;
  }
}
