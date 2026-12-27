package irvine.math.partition;

import java.util.Arrays;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.function.Functions;
import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;

/**
 * Arithmetic on finite vectors encoded as valuations at successive primes.
 * @author Gregory Morse
 */
public final class PrimeIndexArithmetic {

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);

  private PrimeIndexArithmetic() {
  }

  private static Z product(final long a, final long b, final boolean dirichlet) {
    final FactorSequence fa = Jaguar.factor(a);
    final FactorSequence fb = a == b ? fa : Jaguar.factor(b);
    Z result = Z.ONE;
    for (final Z p : fa.toZArray()) {
      final long i = Functions.PRIME_PI.l(p);
      for (final Z q : fb.toZArray()) {
        final long j = Functions.PRIME_PI.l(q);
        final long k = dirichlet ? Math.multiplyExact(i, j) : Math.addExact(i, j - 1);
        final long exponent = (long) fa.getExponent(p) * fb.getExponent(q);
        result = result.multiply(Functions.PRIME.z(k).pow(exponent));
      }
    }
    return result;
  }

  /**
   * Recover the integer encoding the Dirichlet convolution of two valuations.
   * @param a left encoded vector
   * @param b right encoded vector
   * @return encoded convolution
   */
  public static Z dirichlet(final long a, final long b) {
    return product(a, b, true);
  }

  /**
   * Recover the integer encoding the product of two valuation polynomials.
   * @param a left encoded polynomial
   * @param b right encoded polynomial
   * @return encoded product
   */
  public static Z multiply(final long a, final long b) {
    return product(a, b, false);
  }

  private static Polynomial<Z> polynomial(final long n) {
    final FactorSequence fs = Jaguar.factor(n);
    final Z[] factors = fs.toZArray();
    if (factors.length == 0) {
      return RING.zero();
    }
    int max = 0;
    for (final Z p : factors) {
      max = Math.max(max, Functions.PRIME_PI.i(p));
    }
    final Z[] coefficients = new Z[max];
    Arrays.fill(coefficients, Z.ZERO);
    for (final Z p : factors) {
      coefficients[Functions.PRIME_PI.i(p) - 1] = Z.valueOf(fs.getExponent(p));
    }
    return Polynomial.create(coefficients);
  }

  /**
   * Recover the integer encoding the composition of two valuation polynomials.
   * @param a encoded outer polynomial
   * @param b encoded inner polynomial
   * @return encoded composition
   */
  public static Z compose(final long a, final long b) {
    final Polynomial<Z> poly = RING.substitute(polynomial(a), polynomial(b));
    Z result = Z.ONE;
    for (int k = 0; k <= poly.degree(); ++k) {
      final Z coefficient = poly.coeff(k);
      if (!coefficient.isZero()) {
        result = result.multiply(Functions.PRIME.z(k + 1).pow(coefficient.longValueExact()));
      }
    }
    return result;
  }
}
