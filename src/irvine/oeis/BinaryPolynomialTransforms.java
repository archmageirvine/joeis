package irvine.oeis;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.function.Functions;
import irvine.math.polynomial.BinaryPolynomial;
import irvine.math.z.Z;

/**
 * Transforms relating ordinary integer factorization and binary polynomial factorization.
 * @author Gregory Morse
 */
public final class BinaryPolynomialTransforms {

  private BinaryPolynomialTransforms() {
  }

  /**
   * Multiply the binary codes of all polynomial factors as ordinary integers.
   * @param n encoded polynomial
   * @return ordinary product of factor codes
   */
  public static Z ordinaryProduct(final Z n) {
    if (n.isZero()) {
      return Z.ZERO;
    }
    Z prod = Z.ONE;
    for (final Map.Entry<Z, Integer> q : BinaryPolynomial.factor(n).entrySet()) {
      prod = prod.multiply(q.getKey().pow(q.getValue()));
    }
    return prod;
  }

  /**
   * Multiply the prime factors of an integer as encoded binary polynomials.
   * @param n integer
   * @return carryless product of its prime factors
   */
  public static Z carrylessProduct(final Z n) {
    if (n.isZero()) {
      return Z.ZERO;
    }
    Z prod = Z.ONE;
    final FactorSequence fs = Jaguar.factor(n);
    for (final Z p : fs.toZArray()) {
      for (int j = 0; j < fs.getExponent(p); ++j) {
        prod = BinaryPolynomial.multiply(prod, p);
      }
    }
    return prod;
  }

  /**
   * Test whether the two factorizations have the same encoded factors and multiplicities.
   * @param n integer
   * @return true if the two factorizations agree
   */
  public static boolean sameFactors(final Z n) {
    if (n.isZero()) {
      return true;
    }
    final Map<Z, Integer> factors = BinaryPolynomial.factor(n);
    final FactorSequence ordinary = Jaguar.factor(n);
    final Z[] primes = ordinary.toZArray();
    if (primes.length != factors.size()) {
      return false;
    }
    for (final Z p : primes) {
      if (factors.getOrDefault(p, 0) != ordinary.getExponent(p)) {
        return false;
      }
    }
    return true;
  }

  /**
   * Count polynomial factors with multiplicity.
   * @param n encoded polynomial
   * @return number of factors
   */
  public static Z multiplicity(final Z n) {
    return Z.valueOf(BinaryPolynomial.factor(n).values().stream().mapToInt(Integer::intValue).sum());
  }

  /**
   * Count divisors of a binary encoded polynomial.
   * @param n encoded polynomial
   * @return divisor count
   */
  public static Z divisorCount(final Z n) {
    Z result = Z.ONE;
    for (final int e : BinaryPolynomial.factor(n).values()) {
      result = result.multiply(e + 1L);
    }
    return result;
  }

  /**
   * Compute the Moebius function of a binary encoded polynomial.
   * @param n encoded polynomial
   * @return polynomial Moebius function
   */
  public static Z mobius(final Z n) {
    final Map<Z, Integer> factors = BinaryPolynomial.factor(n);
    return factors.values().stream().anyMatch(e -> e > 1) ? Z.ZERO : Z.NEG_ONE.pow(factors.size());
  }

  /**
   * Find the least positive integer with the polynomial's factor multiplicities.
   * @param n encoded polynomial
   * @return least integer with the same factor signature
   */
  public static Z signature(final Z n) {
    final int[] exponents = BinaryPolynomial.factor(n).values().stream().mapToInt(Integer::intValue).toArray();
    Arrays.sort(exponents);
    Z result = Z.ONE;
    for (int k = 0; k < exponents.length; ++k) {
      result = result.multiply(Functions.PRIME.z(k + 1).pow(exponents[exponents.length - 1 - k]));
    }
    return result;
  }

  /**
   * Compute the ordinary sum of the binary codes of the polynomial divisors.
   * @param n encoded polynomial
   * @return sum of codes of the divisors
   */
  public static Z divisorSum(final Z n) {
    final List<Z> divisors = new ArrayList<>();
    divisors.add(Z.ONE);
    for (final Map.Entry<Z, Integer> q : BinaryPolynomial.factor(n).entrySet()) {
      final int size = divisors.size();
      Z power = Z.ONE;
      for (int j = 0; j < q.getValue(); ++j) {
        power = BinaryPolynomial.multiply(power, q.getKey());
        for (int k = 0; k < size; ++k) {
          divisors.add(BinaryPolynomial.multiply(power, divisors.get(k)));
        }
      }
    }
    Z sum = Z.ZERO;
    for (final Z divisor : divisors) {
      sum = sum.add(divisor);
    }
    return sum;
  }

  /**
   * Compute the polynomial quotient if the remainder is zero.
   * @param n encoded dividend
   * @param d encoded divisor
   * @return quotient, or zero when the division is not exact
   */
  public static Z quotientIfExact(final Z n, final Z d) {
    final Z[] qr = BinaryPolynomial.divideAndRemainder(n, d);
    return qr[1].isZero() ? qr[0] : Z.ZERO;
  }

  /**
   * Find the smallest irreducible code at least as large as the specified number.
   * @param n lower bound
   * @return encoded polynomial
   */
  public static Z nextIrreducible(Z n) {
    while (!BinaryPolynomial.isIrreducible(n)) {
      n = n.add(1);
    }
    return n;
  }

  /**
   * Find the largest irreducible code strictly less than the specified number.
   * @param n upper bound
   * @return encoded polynomial, or one if there is none
   */
  public static Z previousIrreducible(Z n) {
    while (n.compareTo(Z.TWO) > 0) {
      n = n.subtract(1);
      if (BinaryPolynomial.isIrreducible(n)) {
        return n;
      }
    }
    return Z.ONE;
  }
}
