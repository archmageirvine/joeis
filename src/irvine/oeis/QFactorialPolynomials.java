package irvine.oeis;

import java.util.Arrays;

import irvine.math.function.Functions;
import irvine.math.group.PolynomialRingField;
import irvine.math.polynomial.Polynomial;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.math.zi.Zi;

/**
 * Products of q-integers and series formed from them.
 * @author Gregory Morse
 */
public final class QFactorialPolynomials {

  private static final PolynomialRingField<Q> RING = new PolynomialRingField<>(Rationals.SINGLETON);
  private final int mPower;
  private int mN;
  private int mLimit = 1;
  private Z[] mCoefficients = {Z.ONE};
  private Z[] mBasis = {};

  /**
   * Create a coefficient generator for a power of the q-factorial.
   * @param power the power
   */
  public QFactorialPolynomials(final int power) {
    mPower = power;
  }

  private static Z get(final Z[] a, final int k) {
    return k >= 0 && k < a.length ? a[k] : Z.ZERO;
  }

  private static Z[] timesGeometric(final Z[] a, final int width, final int limit) {
    final Z[] next = new Z[Math.min(a.length + width - 2, limit) + 1];
    Z total = Z.ZERO;
    for (int j = 0; j < next.length; ++j) {
      total = total.add(get(a, j)).subtract(get(a, j - width));
      next[j] = total;
    }
    return next;
  }

  private void update(final int n, final int limit) {
    if (limit > mLimit || n < mN) {
      if (limit > mLimit) {
        mLimit = Math.max(limit, 2 * mLimit);
      }
      mN = 0;
      mCoefficients = new Z[] {Z.ONE};
    }
    while (mN < n) {
      ++mN;
      for (int i = 0; i < mPower; ++i) {
        mCoefficients = timesGeometric(mCoefficients, mN, mLimit);
      }
    }
  }

  /**
   * Extract a coefficient of a power of the q-factorial.
   * @param n factorial index
   * @param k exponent of q
   * @return the coefficient
   */
  public Z coefficient(final int n, final int k) {
    final int degree = Math.toIntExact((long) mPower * n * (n - 1) / 2);
    if (k < 0 || k > degree) {
      return Z.ZERO;
    }
    final int j = Math.min(k, degree - k);
    update(n, j);
    return get(mCoefficients, j);
  }

  /**
   * Compute a moment of the coefficient distribution.
   * @param n factorial index
   * @param power exponent in the power sum
   * @return the power sum
   */
  public Z moment(final long n, final int power) {
    final int k = Math.toIntExact(n);
    final int degree = Math.toIntExact((long) mPower * k * (k - 1) / 2);
    update(k, degree / 2);
    Z sum = Z.ZERO;
    for (int j = 0; j <= degree / 2; ++j) {
      final Z value = mCoefficients[j].pow(power);
      sum = sum.add(2 * j == degree ? value : value.multiply2());
    }
    return sum;
  }

  /**
   * Coefficient in the triangular basis expansion of 1-q in
   * q^k times the configured power of the (k+1)-st q-factorial.
   * @param n basis index
   * @return the coefficient
   */
  public Z basis(final long n) {
    if (n >= mBasis.length) {
      final int limit = Math.max(Math.toIntExact(n), 2 * mBasis.length);
      mBasis = new Z[limit + 1];
      Arrays.fill(mBasis, Z.ZERO);
      mBasis[0] = Z.ONE;
      if (limit > 0) {
        mBasis[1] = Z.NEG_ONE;
      }
      Z[] a = {Z.ONE};
      for (int k = 1; k < limit; ++k) {
        for (int i = 0; i < mPower; ++i) {
          a = timesGeometric(a, k + 1, limit - k);
        }
        for (int j = 1; j < a.length; ++j) {
          mBasis[k + j] = mBasis[k + j].subtract(mBasis[k].multiply(a[j]));
        }
      }
    }
    return mBasis[Math.toIntExact(n)];
  }

  /**
   * Evaluate a q-factorial at an integral q.
   * @param n factorial index
   * @param q integer base
   * @return the value
   */
  public static Z evaluate(final long n, final long q) {
    Z term = Z.ONE;
    Z product = Z.ONE;
    for (long j = 2; j <= n; ++j) {
      term = term.multiply(q).add(Z.ONE);
      if (term.isZero()) {
        return Z.ZERO;
      }
      product = product.multiply(term);
    }
    return product;
  }

  /**
   * Coefficient of the q-factorial exponential series with q as the series variable.
   * @param n coefficient index
   * @return the coefficient multiplied by n!
   */
  public static Z exponential(final long n) {
    final Z factorial = Functions.FACTORIAL.z(n);
    final QFactorialPolynomials p = new QFactorialPolynomials(1);
    Z total = Z.ZERO;
    for (int k = 0; k <= n; ++k) {
      total = total.add(factorial.divide(Functions.FACTORIAL.z(k)).multiply(p.coefficient(k, Math.toIntExact(n - k))));
    }
    return total;
  }

  /**
   * Use Lagrange inversion on x divided by the q-exponential.
   * @param n coefficient index
   * @param q integer base
   * @return the coefficient multiplied by the n-th q-factorial
   */
  public static Z lambert(final long n, final int q) {
    final Polynomial<Q> exponential = RING.empty();
    Z factorial = Z.ONE;
    Z term = Z.ONE;
    for (int j = 0; j <= n; ++j) {
      if (j > 1) {
        term = term.multiply(q).add(1);
        factorial = factorial.multiply(term);
      }
      exponential.add(new Q(Z.ONE, factorial));
    }
    return RING.pow(exponential, n + 1, Math.toIntExact(n)).coeff(Math.toIntExact(n)).multiply(factorial).divide(n + 1).toZ();
  }

  /**
   * The q-factorial at 1+i, computed in the Gaussian integers.
   * @param n factorial index
   * @return the value
   */
  public static Zi gaussian(final long n) {
    final Zi q = new Zi(Z.ONE, Z.ONE);
    Zi term = new Zi(1);
    Zi product = term;
    for (long j = 2; j <= n; ++j) {
      term = term.multiply(q).add(Z.ONE);
      product = product.multiply(term);
    }
    return product;
  }

  /**
   * Compute the trace or the conjugate difference divided by sqrt(5)
   * of the golden-ratio q-factorial.
   * @param n factorial index
   * @param trace whether to return the trace
   * @return the selected integer
   */
  public static Z golden(final long n, final boolean trace) {
    // a+b*phi is the product and c+d*phi is the next factor; phi^2=phi+1.
    Z a = Z.ONE;
    Z b = Z.ZERO;
    Z c = Z.ONE;
    Z d = Z.ZERO;
    for (long j = 2; j <= n; ++j) {
      final Z oldC = c;
      c = d.add(1);
      d = d.add(oldC);
      final Z bd = b.multiply(d);
      final Z constant = a.multiply(c).add(bd);
      b = a.multiply(d).add(b.multiply(c)).add(bd);
      a = constant;
    }
    return trace ? a.multiply2().add(b) : b;
  }
}
