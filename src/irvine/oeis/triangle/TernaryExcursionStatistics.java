package irvine.oeis.triangle;

import java.util.ArrayList;
import java.util.List;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Binomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.a027.A027307;
import irvine.oeis.a108.A108424;

/**
 * Statistics for nonnegative excursions with steps (2,1), (1,2), and (1,-1).
 * @author Gregory Morse
 */
public abstract class TernaryExcursionStatistics extends BoundedLambdaTable {

  /** Statistics of a complete excursion. */
  protected enum Statistic {
    /** Occurrences of two consecutive descents. */
    DOUBLE_DESCENTS,
    /** Total number of descents. */
    DESCENTS,
    /** Grounded peaks with exactly one up step. */
    HILLS,
    /** Height of the first peak. */
    FIRST_HEIGHT,
    /** Abscissa of the first peak. */
    FIRST_ABSCISSA,
    /** Abscissa of the first return, divided by three. */
    FIRST_RETURN,
    /** Number of (2,1) steps before the first descent. */
    FIRST_SMALL_UPS,
    /** Number of (1,2) steps before the first descent. */
    FIRST_LARGE_UPS,
    /** Occurrences of three consecutive descents. */
    TRIPLE_DESCENTS,
    /** Grounded excursions of the form u^p d^p or U^p d^(2p). */
    PYRAMIDS,
    /** Excursions having no pyramids. */
    NO_PYRAMIDS,
    /** Grounded excursions of the form u^p d^p. */
    SMALL_PYRAMIDS,
    /** Sum of geometric heights of the pyramids. */
    PYRAMID_HEIGHT,
    /** Height of the last peak. */
    LAST_HEIGHT
  }

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);

  /**
   * Construct the selected histogram.
   * @param offset flat sequence offset
   * @param statistic selected feature
   */
  protected TernaryExcursionStatistics(final int offset, final Statistic statistic) {
    super(offset, first(statistic), 1, first(statistic), n -> last(statistic, n), new Counter(statistic)::value);
  }

  private static int first(final Statistic stat) {
    switch (stat) {
      case FIRST_HEIGHT:
      case FIRST_ABSCISSA:
      case FIRST_RETURN:
      case LAST_HEIGHT:
        return 1;
      default:
        return 0;
    }
  }

  private static int last(final Statistic stat, final int n) {
    switch (stat) {
      case DOUBLE_DESCENTS:
        return Math.max(0, 2 * n - 1);
      case TRIPLE_DESCENTS:
        return Math.max(0, 2 * n - 2);
      case DESCENTS:
      case FIRST_HEIGHT:
      case FIRST_ABSCISSA:
      case PYRAMID_HEIGHT:
      case LAST_HEIGHT:
        return 2 * n;
      case NO_PYRAMIDS:
        return 0;
      default:
        return n;
    }
  }

  private static final class Counter {
    private final Statistic mStat;
    private final DirectSequence mPaths = DirectSequence.create(new A027307());
    private final DirectSequence mPrimitive = DirectSequence.create(new A108424());
    private final List<Polynomial<Z>> mRows = new ArrayList<>();
    private List<Polynomial<Z>> mTriples = List.of(RING.one());

    private Counter(final Statistic stat) {
      mStat = stat;
      mRows.add(RING.one());
    }

    private Polynomial<Z> atHeight(final int h) {
      return h < 0 || h >= mTriples.size() ? RING.zero() : mTriples.get(h);
    }

    private Polynomial<Z> tripleRow(final int n) {
      // Sweep downward in height at fixed number of up steps. Retain the
      // number of final down steps as 0, 1, or at least 2.
      final List<Polynomial<Z>> current = new ArrayList<>();
      for (int h = 2 * n; h >= 0; --h) {
        current.add(RING.zero());
      }
      Polynomial<Z> noDown = RING.zero();
      Polynomial<Z> oneDown = RING.zero();
      Polynomial<Z> moreDown = RING.zero();
      for (int h = 2 * n; h >= 0; --h) {
        moreDown = RING.add(oneDown, moreDown.shift(1));
        oneDown = noDown;
        noDown = RING.add(atHeight(h - 1), atHeight(h - 2));
        current.set(h, RING.add(RING.add(noDown, oneDown), moreDown));
      }
      mTriples = current;
      return current.get(0);
    }

    private Polynomial<Z> firstPeakKernel(final int n, final int u, final int v) {
      final Z smaller = mPaths.a(n - 1);
      final Z larger = mPrimitive.a(n).subtract(smaller);
      return RING.add(RING.monomial(smaller, u), RING.monomial(larger, v));
    }

    private Polynomial<Z> kernel(final int n) {
      final Z count = mPrimitive.a(n);
      switch (mStat) {
        case FIRST_HEIGHT:
          return firstPeakKernel(n, 1, 2);
        case FIRST_ABSCISSA:
          return firstPeakKernel(n, 2, 1);
        case FIRST_SMALL_UPS:
          return firstPeakKernel(n, 1, 0);
        case FIRST_LARGE_UPS:
          return firstPeakKernel(n, 0, 1);
        case LAST_HEIGHT:
          return n == 1 ? Polynomial.create(count, mPaths.a(n - 1).add(1), Z.ONE)
            : Polynomial.create(count, mPaths.a(n - 1));
        case HILLS:
          return n == 1 ? RING.monomial(Z.TWO, 1) : RING.monomial(count, 0);
        case SMALL_PYRAMIDS:
          return Polynomial.create(count.subtract(1), Z.ONE);
        case PYRAMIDS:
          return Polynomial.create(count.subtract(2), Z.TWO);
        case NO_PYRAMIDS:
          return RING.monomial(count.subtract(2), 0);
        case PYRAMID_HEIGHT:
          return RING.add(RING.add(RING.monomial(count.subtract(2), 0), RING.monomial(Z.ONE, n)), RING.monomial(Z.ONE, 2 * n));
        default:
          throw new UnsupportedOperationException(mStat.toString());
      }
    }

    private Polynomial<Z> row(final int n) {
      while (n >= mRows.size()) {
        final int r = mRows.size();
        if (mStat == Statistic.TRIPLE_DESCENTS) {
          mRows.add(tripleRow(r));
        } else {
          Polynomial<Z> sum = RING.zero();
          for (int i = 1; i <= r; ++i) {
            sum = RING.add(sum, RING.multiply(kernel(i), mRows.get(r - i)));
          }
          mRows.add(sum);
        }
      }
      return mRows.get(n);
    }

    private Z value(final int n, final int k) {
      if (n == 0) {
        return Z.ONE;
      }
      switch (mStat) {
        case DESCENTS:
          return Binomial.binomial(n, 2L * n - k).multiply(Binomial.binomial((long) n + k, n - 1)).divide(n);
        case DOUBLE_DESCENTS:
          return Integers.SINGLETON.sum(0, k, j -> Binomial.binomial(n, j).multiply(Binomial.binomial(n, k - j))
            .multiply(Binomial.binomial(n + j, k + 1))).divide(n);
        case FIRST_RETURN:
          return mPrimitive.a(k).multiply(mPaths.a(n - k));
        case LAST_HEIGHT:
          return row(n - 1).coeff(k - 1).add(k < 2 ? Z.ZERO : row(n - 1).coeff(k - 2));
        default:
          return row(n).coeff(k);
      }
    }
  }
}
