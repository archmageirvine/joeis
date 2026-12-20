package irvine.oeis.a206;

import java.util.function.IntBinaryOperator;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A206301 G.f. satisfies: A(x) = Sum_{n&gt;=0} x^n * Product_{k=1..n} A(x^k).
 * @author Gregory Morse
 */
public class A206301 extends Sequence0 {

  /** Construct the sequence. */
  public A206301() {
    this((j, k) -> 1);
  }

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);
  private final Polynomial<Z> mA = RING.empty();
  private final IntBinaryOperator mExponent;

  /**
   * Construct a sum of products with given exponents.
   * @param exponent exponent of A(x^k) in the summand with leading degree j
   */
  protected A206301(final IntBinaryOperator exponent) {
    mExponent = exponent;
  }

  @Override
  public Z next() {
    final int n = mA.size();
    if (n == 0) {
      mA.add(Z.ONE);
      return Z.ONE;
    }
    Z total = Z.ZERO;
    for (int j = 1; j <= n; ++j) {
      final int degree = n - j;
      Polynomial<Z> product = RING.one();
      for (int k = 1; k <= Math.min(j, degree); ++k) {
        final int exponent = mExponent.applyAsInt(j, k);
        if (exponent != 0) {
          product = RING.multiply(product, RING.pow(mA.substitutePower(k, degree), exponent, degree), degree);
        }
      }
      total = total.add(product.coeff(degree));
    }
    mA.add(total);
    return total;
  }
}
