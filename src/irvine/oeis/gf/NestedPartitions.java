package irvine.oeis.gf;

import java.util.ArrayList;
import java.util.List;
import java.util.function.IntFunction;

import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * Counts iterated partitions and their marked parts by weighted products.
 * @author Gregory Morse
 */
public final class NestedPartitions {

  /** Statistic selected from an iterated partition. */
  public enum Statistic {
    /** Number of objects. */
    COUNT,
    /** Total number of parts at the outermost level. */
    IMMEDIATE,
    /** Total number of parts at the innermost level. */
    LEAVES
  }

  private static final class Level {
    private final boolean mStrict;
    private final Statistic mStatistic;
    private final IntFunction<Z> mBase;
    private final Level mParent;
    private final List<Z> mCount = new ArrayList<>();
    private final List<Z> mParts = new ArrayList<>();
    private final List<Z> mLog = new ArrayList<>();
    private final List<Z> mMark = new ArrayList<>();

    private Level(final boolean strict, final Statistic statistic, final Level parent) {
      mStrict = strict;
      mStatistic = statistic;
      mParent = parent;
      mBase = parent != null ? null : strict ? Functions.DISTINCT_PARTITIONS::z : Functions.PARTITIONS::z;
      mCount.add(Z.ONE);
      mParts.add(Z.ZERO);
      mLog.add(Z.ZERO);
      mMark.add(Z.ZERO);
    }

    private Z logWeight(final int n, final int d) {
      final Z q = mParent.mCount.get(d);
      final Z value = q.pow(n / d).multiply(d);
      return mStrict && ((n / d) & 1) == 0 ? value.negate() : value;
    }

    private Z markWeight(final int n, final int d) {
      final int e = n / d;
      final Z value;
      if (mParent == null) {
        value = Z.ONE;
      } else {
        final Z q = mParent.mCount.get(d);
        final Z w = mStatistic == Statistic.IMMEDIATE ? q : mParent.mParts.get(d);
        value = q.pow(e - 1).multiply(w);
      }
      return mStrict && (e & 1) == 0 ? value.negate() : value;
    }

    private static Z convolve(final int n, final List<Z> a, final List<Z> b) {
      Z sum = Z.ZERO;
      for (int k = 1; k <= n; ++k) {
        sum = sum.add(a.get(k).multiply(b.get(n - k)));
      }
      return sum;
    }

    private void extend(final int limit) {
      for (int n = mCount.size(); n <= limit; ++n) {
        // F = prod_d (1-q_d*x^d)^(-1), or prod_d (1+q_d*x^d) when strict.
        // F'/F gives the recurrence for F; the marker derivative is F times mMark.
        Z log = Z.ZERO;
        Z mark = Z.ZERO;
        for (int d = 1; d <= n / d; ++d) {
          if (n % d == 0) {
            final int e = n / d;
            if (mBase == null) {
              log = log.add(logWeight(n, d));
              if (d != e) {
                log = log.add(logWeight(n, e));
              }
            }
            if (mStatistic != Statistic.COUNT) {
              mark = mark.add(markWeight(n, d));
              if (d != e) {
                mark = mark.add(markWeight(n, e));
              }
            }
          }
        }
        mLog.add(log);
        mCount.add(mBase == null ? convolve(n, mLog, mCount).divide(n) : mBase.apply(n));
        if (mStatistic != Statistic.COUNT) {
          mMark.add(mark);
          mParts.add(convolve(n, mMark, mCount));
        }
      }
    }

    private Z term(final int n) {
      return (mStatistic == Statistic.COUNT ? mCount : mParts).get(n);
    }
  }

  private final List<Level> mLevels = new ArrayList<>();
  private final boolean mOuterStrict;
  private final boolean mInnerStrict;
  private final Statistic mStatistic;

  /**
   * Use the same restriction at each level.
   * @param strict whether each partition has distinct parts
   * @param statistic desired statistic
   */
  public NestedPartitions(final boolean strict, final Statistic statistic) {
    this(strict, strict, statistic);
  }

  /**
   * Construct the iterated partition model.
   * @param outerStrict whether levels above the innermost one have distinct parts
   * @param innerStrict whether the innermost partition has distinct parts
   * @param statistic desired statistic
   */
  public NestedPartitions(final boolean outerStrict, final boolean innerStrict, final Statistic statistic) {
    mOuterStrict = outerStrict;
    mInnerStrict = innerStrict;
    mStatistic = statistic;
  }

  private void ensure(final int n, final int depth) {
    for (int k = 0; k < depth; ++k) {
      if (k == mLevels.size()) {
        mLevels.add(new Level(k == 0 ? mInnerStrict : mOuterStrict, mStatistic,
          k == 0 ? null : mLevels.get(k - 1)));
      }
      mLevels.get(k).extend(n);
    }
  }

  private Z term(final int n, final int depth) {
    if (depth == 0) {
      return mStatistic == Statistic.COUNT || n != 0 ? Z.ONE : Z.ZERO;
    }
    return mLevels.get(depth - 1).term(n);
  }

  /**
   * Evaluate a count or first moment at a given weight and depth.
   * @param n weight
   * @param depth number of partition levels
   * @return the selected value
   */
  public Z at(final long n, final long depth) {
    final int weight = Math.toIntExact(n);
    final int k = Math.toIntExact(depth);
    ensure(weight, k);
    return term(weight, k);
  }

  private Z difference(final int n, final int k) {
    Z result = Z.ZERO;
    Z choose = Z.ONE;
    for (int j = 0; j <= k; ++j) {
      result = result.signedAdd(((k - j) & 1) == 0, choose.multiply(term(n, j)));
      if (j < k) {
        choose = choose.multiply(k - j).divide(j + 1);
      }
    }
    return result;
  }

  /**
   * Extract the proper depth count or first moment by finite difference.
   * @param n weight
   * @param depth number of levels to extract
   * @return the proper value
   */
  public Z proper(final long n, final long depth) {
    final int weight = Math.toIntExact(n);
    final int k = Math.toIntExact(depth);
    ensure(weight, k);
    return difference(weight, k);
  }

  /**
   * Sum the proper values over all depths for a uniform restriction.
   * @param n weight
   * @param byDepth multiply each summand by its depth
   * @return the total
   */
  public Z sumProper(final long n, final boolean byDepth) {
    final int weight = Math.toIntExact(n);
    final int depth = Math.max(0, weight - (mOuterStrict ? 2 : 1));
    ensure(weight, depth);
    Z sum = Z.ZERO;
    for (int k = 0; k <= depth; ++k) {
      final Z term = difference(weight, k);
      sum = sum.add(byDepth ? term.multiply(k) : term);
    }
    return sum;
  }
}
