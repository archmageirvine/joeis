package irvine.oeis.a206;

import java.util.function.IntBinaryOperator;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.memory.MemorySequence;

/**
 * A206301 G.f. satisfies: A(x) = Sum_{n&gt;=0} x^n * Product_{k=1..n} A(x^k).
 * @author Gregory Morse
 */
public class A206301 extends MemorySequence {

  /** Construct the sequence. */
  public A206301() {
    this((j, k) -> 1);
  }

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);
  private final IntBinaryOperator mExponent;

  /**
   * Construct a sum of products with given exponents.
   * @param exponent exponent of A(x^k) in the summand with leading degree j
   */
  protected A206301(final IntBinaryOperator exponent) {
    mExponent = exponent;
  }

  @Override
  protected Z computeNext() {
    final int n = size();
    if (n == 0) {
      return Z.ONE;
    }
    final Polynomial<Z> a = polynomial();
    Z total = Z.ZERO;
    for (int j = 1; j <= n; ++j) {
      final int degree = n - j;
      Polynomial<Z> product = RING.one();
      for (int k = 1; k <= Math.min(j, degree); ++k) {
        final int exponent = mExponent.applyAsInt(j, k);
        if (exponent != 0) {
          product = RING.multiply(product, RING.pow(a.substitutePower(k, degree), exponent, degree), degree);
        }
      }
      total = total.add(product.coeff(degree));
    }
    return total;
  }
}
