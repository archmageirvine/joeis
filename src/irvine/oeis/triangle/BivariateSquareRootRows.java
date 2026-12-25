package irvine.oeis.triangle;

import java.util.ArrayList;
import java.util.List;
import java.util.function.IntUnaryOperator;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;

/**
 * Coefficient rows of (P + Q sqrt(D)) / (x^s S), where D(0,y)=1 and S(0,y) is a nonzero constant.
 * @author Gregory Morse
 */
public abstract class BivariateSquareRootRows extends BoundedLambdaTable {

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);

  /**
   * Construct the coefficient triangle.
   * @param offset flat sequence offset
   * @param bound inclusive maximum column for a row
   * @param shift exponent of the removable monomial x in the denominator
   * @param p terms of P, as triples of x exponent, y exponent and coefficient
   * @param q terms of Q
   * @param denominator terms of S, with the constant term first
   * @param radicand terms of D, with the constant term first
   */
  protected BivariateSquareRootRows(final int offset, final IntUnaryOperator bound, final int shift,
                                    final int[][] p, final int[][] q, final int[][] denominator, final int[][] radicand) {
    super(offset, 0, 1, 0, bound, new Engine(shift, p, q, denominator, radicand)::term);
  }

  private static Polynomial<Z> divide(final Polynomial<Z> a, final Z d) {
    if (d.isOne()) {
      return a;
    }
    final List<Z> c = new ArrayList<>();
    for (int k = 0; k <= a.degree(); ++k) {
      final Z[] dr = a.coeff(k).divideAndRemainder(d);
      if (!dr[1].isZero()) {
        throw new ArithmeticException("Nonintegral series coefficient.");
      }
      c.add(dr[0]);
    }
    return RING.create(c);
  }

  private static Z scaled(final int[] term) {
    return Z.valueOf(term[2]).shiftLeft(2L * term[0]);
  }

  private static Polynomial<Z> multiple(final Polynomial<Z> row, final int shift, final Z scalar) {
    return RING.multiply(row, scalar).shift(shift);
  }

  private static final class Engine {
    private final int[][] mP;
    private final int[][] mQ;
    private final int[][] mS;
    private final int[][] mD;
    private final int mShift;
    private final List<Polynomial<Z>> mRoot = new ArrayList<>();
    private final List<Polynomial<Z>> mScaled = new ArrayList<>();
    private final List<Polynomial<Z>> mRows = new ArrayList<>();

    private Engine(final int shift, final int[][] p, final int[][] q, final int[][] s, final int[][] d) {
      mShift = shift;
      mP = p;
      mQ = q;
      mS = s;
      mD = d;
      mRoot.add(RING.one());
      for (int k = 0; k < shift; ++k) {
        if (!RING.isZero(numerator(k))) {
          throw new IllegalArgumentException("The numerator does not vanish to the specified order.");
        }
      }
    }

    private void root(final int degree) {
      // Replacing x by 4*x makes every square-root coefficient integral.
      // For W^2=D, compare coefficients in 2*D*W'=D'*W.
      while (degree >= mRoot.size()) {
        final int n = mRoot.size();
        Polynomial<Z> row = RING.zero();
        for (int j = 1; j < mD.length; ++j) {
          final int[] t = mD[j];
          final int i = t[0];
          if (i <= n) {
            row = RING.add(row, multiple(mRoot.get(n - i), t[1], scaled(t).multiply(3L * i - 2L * n)));
          }
        }
        mRoot.add(divide(row, Z.valueOf(2L * n)));
      }
    }

    private Polynomial<Z> numerator(final int n) {
      root(n);
      Polynomial<Z> row = RING.zero();
      for (final int[] t : mP) {
        if (t[0] == n) {
          row = RING.add(row, RING.monomial(scaled(t), t[1]));
        }
      }
      for (final int[] t : mQ) {
        if (t[0] <= n) {
          row = RING.add(row, multiple(mRoot.get(n - t[0]), t[1], scaled(t)));
        }
      }
      return row;
    }

    private Z term(final int n, final int k) {
      while (n >= mRows.size()) {
        final int r = mRows.size();
        Polynomial<Z> z = numerator(r + mShift);
        for (int j = 1; j < mS.length; ++j) {
          final int[] t = mS[j];
          if (t[0] <= r) {
            z = RING.subtract(z, multiple(mScaled.get(r - t[0]), t[1], scaled(t)));
          }
        }
        z = divide(z, Z.valueOf(mS[0][2]));
        mScaled.add(z);
        mRows.add(divide(z, Z.ONE.shiftLeft(2L * (r + (long) mShift))));
      }
      return mRows.get(n).coeff(k);
    }
  }
}
