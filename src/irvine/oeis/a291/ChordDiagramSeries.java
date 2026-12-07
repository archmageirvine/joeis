package irvine.oeis.a291;

import java.util.ArrayList;
import java.util.List;

import irvine.math.group.IntegerField;
import irvine.math.group.PolynomialRingField;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Z;

/**
 * Polynomial coefficients for A291843 and its derived series A291844.
 * @author Gregory Morse
 */
final class ChordDiagramSeries {

  private static final PolynomialRingField<Z> RING = new PolynomialRingField<>(IntegerField.SINGLETON);
  private final int mDegree;
  private final Polynomial<Z> mWeight;
  private final List<Polynomial<Z>> mZ = new ArrayList<>();
  private final List<Polynomial<Z>> mSquares = new ArrayList<>();
  private final List<Polynomial<Z>> mU = new ArrayList<>();
  private final List<Polynomial<Z>> mDenominator = new ArrayList<>();
  private final List<Polynomial<Z>> mDerived = new ArrayList<>();

  ChordDiagramSeries(final int degree) {
    this(degree, RING.x());
  }

  ChordDiagramSeries(final Z weight) {
    this(0, RING.monomial(weight, 0));
  }

  private ChordDiagramSeries(final int degree, final Polynomial<Z> weight) {
    mDegree = degree;
    mWeight = weight;
    mZ.add(RING.one());
    mSquares.add(RING.one());
    mU.add(RING.zero());
    mDenominator.add(RING.one());
    mDerived.add(RING.one());
  }

  private Polynomial<Z> product(final Polynomial<Z> a, final Polynomial<Z> b) {
    return RING.multiply(a, b, mDegree);
  }

  private Polynomial<Z> product(final List<Polynomial<Z>> a, final List<Polynomial<Z>> b, final int n) {
    Polynomial<Z> sum = RING.zero();
    for (int k = 0; k <= n; ++k) {
      sum = RING.add(sum, product(a.get(k), b.get(n - k)));
    }
    return sum;
  }

  private Polynomial<Z> weighted(final Polynomial<Z> p) {
    return product(p, mWeight);
  }

  private Polynomial<Z> scaled(final Polynomial<Z> p, final long factor) {
    return RING.multiply(p, Z.valueOf(factor));
  }

  private Polynomial<Z> combine(final Polynomial<Z> p, final long c0, final long c1, final long c2) {
    return RING.add(scaled(p, c0), weighted(RING.add(scaled(p, c1), weighted(scaled(p, c2)))));
  }

  private Polynomial<Z> at(final List<Polynomial<Z>> terms, final int n) {
    return n < 0 ? RING.zero() : terms.get(n);
  }

  private Polynomial<Z> nextRow(final int n) {
    // Clear the denominators of the defining differential equation and
    // replace 2*z*z' by (z^2)' before extracting the coefficient of x^n.
    Polynomial<Z> sum = combine(at(mZ, n - 1), 2L * n - 1, -2L * n, 0);
    sum = RING.add(sum, combine(at(mZ, n - 2), 1, 2L * n - 2, 4L - 2L * n));
    sum = RING.add(sum, combine(at(mZ, n - 3), 0, 3, 2));
    sum = RING.add(sum, combine(at(mZ, n - 4), 0, 0, 2));
    sum = RING.add(sum, combine(at(mSquares, n - 1), 0, n, 0));
    sum = RING.add(sum, combine(at(mSquares, n - 2), 0, n - 1L, n - 2L));
    sum = RING.add(sum, combine(at(mSquares, n - 3), 0, 0, n - 3L));
    switch (n) {
      case 1:
        return RING.add(sum, combine(RING.one(), -1, 1, 0));
      case 2:
        return RING.add(sum, combine(RING.one(), 0, -3, 0));
      case 3:
        return RING.add(sum, combine(RING.one(), 0, 0, -2));
      default:
        return sum;
    }
  }

  private void expand(final int n) {
    while (mZ.size() <= n) {
      final int j = mZ.size();
      final Polynomial<Z> p = nextRow(j);
      mU.add(RING.add(p, mZ.get(j - 1)));
      mZ.add(p);
      mSquares.add(product(mZ, mZ, j));
    }
  }

  Z coefficient(final int n, final int k) {
    expand(n);
    return mZ.get(n).coeff(k);
  }

  Z derivedCoefficient(final int n, final int k) {
    expand(n + 1);
    // u=(1+x)z-1. The derived series is (1+t*x)*(u/x) / ((1+t*u)*z^2).
    while (mDerived.size() <= n) {
      final int j = mDerived.size();
      mDenominator.add(RING.add(mSquares.get(j), weighted(product(mU, mSquares, j))));
      Polynomial<Z> p = RING.add(mU.get(j + 1), weighted(mU.get(j)));
      for (int i = 1; i <= j; ++i) {
        p = RING.subtract(p, product(mDenominator.get(i), mDerived.get(j - i)));
      }
      mDerived.add(p);
    }
    return mDerived.get(n).coeff(k);
  }
}
