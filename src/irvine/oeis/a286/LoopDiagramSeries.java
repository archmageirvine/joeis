package irvine.oeis.a286;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;

/**
 * Coefficients in x of the diagram generating functions, as polynomials in the
 * loop weight. A fixed column only requires terms through its own degree.
 * @author Gregory Morse
 */
final class LoopDiagramSeries {

  enum Equation {
    SELF_ENERGY,
    SKELETON_VERTEX,
    UNSCREENED_VERTEX,
    QUENCHED_VERTEX
  }

  private static Polynomial<Z> divide(final Polynomial<Z> p, final Z d) {
    final Polynomial<Z> res = RING.empty();
    for (final Z c : p) {
      res.add(c.divide(d));
    }
    return res;
  }

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);
  private final Equation mEquation;
  private final int mDegree;
  private final Polynomial<Z> mWeight;
  private final List<Polynomial<Z>> mRows = new ArrayList<>();
  private final List<Polynomial<Z>> mSquares = new ArrayList<>();
  private final List<Polynomial<Z>> mCubes = new ArrayList<>();
  private final List<Polynomial<Z>> mDerived = new ArrayList<>();

  LoopDiagramSeries(final Equation equation, final int degree, final boolean rowSum) {
    mEquation = equation;
    mDegree = degree;
    mWeight = rowSum ? RING.one() : RING.x();
    final Polynomial<Z> initial = equation == Equation.QUENCHED_VERTEX ? RING.zero() : RING.one();
    mRows.add(initial);
    mSquares.add(initial);
    mCubes.add(initial);
    mDerived.add(RING.one());
  }

  private Polynomial<Z> product(final List<Polynomial<Z>> a, final List<Polynomial<Z>> b, final int n) {
    return product(a, b, n, 0);
  }

  private Polynomial<Z> product(final List<Polynomial<Z>> a, final List<Polynomial<Z>> b, final int n, final int start) {
    Polynomial<Z> sum = RING.zero();
    for (int j = start; j <= n - start; ++j) {
      sum = RING.add(sum, RING.multiply(a.get(j), b.get(n - j), mDegree));
    }
    return sum;
  }

  private Polynomial<Z> weighted(final Polynomial<Z> a) {
    return RING.multiply(a, mWeight, mDegree);
  }

  private Polynomial<Z> scale(final Polynomial<Z> a, final long multiplier) {
    return RING.multiply(a, Z.valueOf(multiplier));
  }

  private Polynomial<Z> nextRow(final int n) {
    final int d = n - 1;
    final Polynomial<Z> p = mRows.get(d);
    final Polynomial<Z> s = mSquares.get(d);
    final Polynomial<Z> b = d == 0 ? RING.zero() : mSquares.get(d - 1);
    final Polynomial<Z> c = d == 0 ? RING.zero() : mCubes.get(d - 1);
    switch (mEquation) {
      case SELF_ENERGY:
        // A286781: expand the differential equation, using (Y^2)' = 2 Y Y'.
        return RING.add(RING.add(scale(p, 2L * d), weighted(p)),
          RING.subtract(RING.add(scale(s, 2), scale(RING.subtract(weighted(b), b), d)), c));
      case SKELETON_VERTEX:
        // A286795: the derivative supplies (n-1) [x^(n-1)] Y^2.
        return RING.add(scale(s, n), weighted(RING.add(scale(RING.subtract(s, p), 2),
          RING.add(weighted(b), RING.subtract(c, weighted(c))))));
      case UNSCREENED_VERTEX:
        // A286798: clear the denominator and use derivatives of Y^2 and Y^3.
        return RING.add(scale(s, n), weighted(RING.add(
          RING.subtract(divide(scale(s, d), Z.TWO), scale(p, d)), scale(c, n))));
      default:
        throw new IllegalStateException();
    }
  }

  private Polynomial<Z> nextQuenchedRow(final int n) {
    if (n == 1) {
      return RING.one();
    }
    // A286800: clear denominators and collect derivatives of Y, Y^2 and Y^3.
    final long d = n - 1L;
    final long e = n + 4L;
    final Polynomial<Z> square = mSquares.get(n - 1);
    final Polynomial<Z> plain = RING.add(scale(mSquares.get(n), n + 1L),
      RING.subtract(square, scale(mRows.get(n - 1), 2)));
    Polynomial<Z> loop = n == 2 ? RING.monomial(Z.TWO, 0) : RING.zero();
    loop = RING.add(loop, scale(RING.subtract(mSquares.get(n - 2), mRows.get(n - 2)), e));
    loop = RING.subtract(loop, divide(scale(mCubes.get(n - 2), e), Z.THREE));
    loop = RING.add(loop, divide(scale(square, d), Z.TWO));
    loop = RING.subtract(loop, divide(scale(mCubes.get(n - 1), d), Z.THREE));
    return RING.add(plain, weighted(loop));
  }

  Polynomial<Z> row(final int n) {
    while (mRows.size() <= n) {
      final int j = mRows.size();
      if (mEquation == Equation.QUENCHED_VERTEX) {
        // The zero constant row makes these two products independent of Y_j.
        mSquares.add(product(mRows, mRows, j, 1));
        mCubes.add(product(mSquares, mRows, j, 1));
        mRows.add(nextQuenchedRow(j));
      } else {
        mRows.add(nextRow(j));
        mSquares.add(product(mRows, mRows, j));
        mCubes.add(product(mSquares, mRows, j));
      }
    }
    return mRows.get(n);
  }

  Z coefficient(final int n, final int k) {
    return row(n).coeff(k);
  }

  Function<Long, Z> column(final int k) {
    return n -> coefficient(Math.toIntExact(n), k);
  }

  Function<Long, Z> derivedColumn(final int k) {
    return n -> derivedCoefficient(Math.toIntExact(n), k);
  }

  Z vertex(final int n, final int k) {
    return n == 0 ? Z.ONE : coefficient(n - 1, k).multiply(2L * n - 1);
  }

  Z derivedCoefficient(final int n, final int k) {
    return derived(n).coeff(k);
  }

  private Polynomial<Z> derived(final int n) {
    row(n);
    while (mDerived.size() <= n) {
      final int j = mDerived.size();
      final Polynomial<Z> c = product(mRows, mDerived, j - 1);
      // A286783 is Y/(1-(1-t)xY); A286796 is Y/(1-t*xY).
      final Polynomial<Z> addend = mEquation == Equation.SELF_ENERGY ? RING.subtract(c, weighted(c)) : weighted(c);
      mDerived.add(RING.add(mRows.get(j), addend));
    }
    return mDerived.get(n);
  }
}
