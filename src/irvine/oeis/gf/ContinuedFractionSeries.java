package irvine.oeis.gf;

import java.util.ArrayList;
import java.util.List;
import java.util.function.IntFunction;
import java.util.function.IntUnaryOperator;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.series.AbstractInfiniteSeries;
import irvine.math.z.Integers;
import irvine.math.z.Z;

/**
 * An ordinary generating function given by a continued fraction with unit constant denominators.
 * @author Gregory Morse
 */
public class ContinuedFractionSeries extends AbstractInfiniteSeries<Z> {

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);
  private final List<Z> mCoefficients = new ArrayList<>();
  private final IntUnaryOperator mOrder;
  private final IntFunction<Polynomial<Z>> mWeight;
  private final IntUnaryOperator mDiagonal;
  private Polynomial<Z> mPreviousP = RING.zero();
  private Polynomial<Z> mP = RING.one();
  private Polynomial<Z> mPreviousQ = RING.one();
  private Polynomial<Z> mQ;
  private int mDepth = 1;
  private long mPrecision = 0;

  /**
   * Construct 1/(D(0) - W(1)/(D(1) - W(2)/(D(2) - ...))).
   * @param order lowest degree of W(k), for k starting at 1
   * @param weight W(k), after removing its lowest power of x
   * @param diagonal D(k) = 1 - x^diagonal(k), with zero denoting D(k) = 1
   */
  public ContinuedFractionSeries(final IntUnaryOperator order, final IntFunction<Polynomial<Z>> weight,
                                 final IntUnaryOperator diagonal) {
    mOrder = order;
    mWeight = weight;
    mDiagonal = diagonal;
    mQ = withDiagonal(RING.one(), diagonal.applyAsInt(0));
    mPrecision = mOrder.applyAsInt(1);
  }

  /**
   * Construct a continued fraction with D(k) = 1 and W(k) a power of x.
   * @param order exponent of W(k)
   */
  public ContinuedFractionSeries(final IntUnaryOperator order) {
    this(order, k -> RING.one(), k -> 0);
  }

  /**
   * Return the two-term polynomial a + b*x^n.
   * @param a constant coefficient
   * @param b other coefficient
   * @param n exponent
   * @return the polynomial
   */
  public static Polynomial<Z> binomial(final int a, final int b, final int n) {
    return RING.add(Polynomial.create(a), RING.monomial(Z.valueOf(b), n));
  }

  private static Polynomial<Z> withDiagonal(final Polynomial<Z> p, final int diagonal) {
    return diagonal == 0 ? p : RING.subtract(p, p.shift(diagonal));
  }

  private void extend() {
    final Polynomial<Z> weight = mWeight.apply(mDepth);
    final int shift = mOrder.applyAsInt(mDepth);
    final int diagonal = mDiagonal.applyAsInt(mDepth);
    final Polynomial<Z> p = RING.subtract(withDiagonal(mP, diagonal), RING.multiply(weight, mPreviousP).shift(shift));
    final Polynomial<Z> q = RING.subtract(withDiagonal(mQ, diagonal), RING.multiply(weight, mPreviousQ).shift(shift));
    mPreviousP = mP;
    mPreviousQ = mQ;
    mP = p;
    mQ = q;
    // Consecutive convergents first differ at the sum of the orders of the numerators.
    mPrecision += mOrder.applyAsInt(++mDepth);
  }

  @Override
  public Z coeff(final long n) {
    if (n < 0) {
      return Z.ZERO;
    }
    while (mPrecision <= n) {
      extend();
    }
    while (mCoefficients.size() <= n) {
      final int k = mCoefficients.size();
      Z c = mP.coeff(k);
      for (int j = 1; j <= Math.min(k, mQ.degree()); ++j) {
        final Z d = mQ.coeff(j);
        if (!d.isZero()) {
          c = c.subtract(d.multiply(mCoefficients.get(k - j)));
        }
      }
      mCoefficients.add(c);
    }
    return mCoefficients.get(Math.toIntExact(n));
  }
}
