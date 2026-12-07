package irvine.oeis;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.function.IntUnaryOperator;

import irvine.math.group.IntegerField;
import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Binomial;
import irvine.math.z.Z;

/**
 * Counts permutations by occurrences of consecutive patterns.
 * Uses the Goulden-Jackson cluster method for permutations (Elizalde and Noy).
 * The patterns must be distinct, with none a consecutive subpattern of another.
 * @author Gregory Morse
 */
public class ConsecutivePatternSequence extends AbstractSequence {

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(IntegerField.SINGLETON);
  private static final Polynomial<Z> MARK = Polynomial.create(-1, 1);

  private static final class Pattern {
    private final int[] mRanks;
    private final List<int[]> mProjections = new ArrayList<>();
    private final List<Overlap> mPredecessors = new ArrayList<>();
    private int mTail;

    private Pattern(final int[] ranks) {
      mRanks = ranks.clone();
    }

    private int projection(final int[] positions) {
      for (int k = 0; k < mProjections.size(); ++k) {
        if (Arrays.equals(positions, mProjections.get(k))) {
          return k;
        }
      }
      mProjections.add(positions);
      return mProjections.size() - 1;
    }
  }

  private static final class Overlap {
    private final int mPrevious;
    private final int mProjection;
    private final int mNewLength;
    private final int[] mAnchors;
    private final int[] mFreshBelow;

    private Overlap(final Pattern left, final Pattern right, final int previous, final int shared) {
      mPrevious = previous;
      mNewLength = right.mRanks.length - shared;
      mAnchors = new int[right.mRanks.length];
      mFreshBelow = new int[mAnchors.length];
      Arrays.fill(mAnchors, -1);
      for (int j = 0; j < shared; ++j) {
        mAnchors[right.mRanks[j] - 1] = -2;
      }
      final int[] tracked = new int[shared];
      int used = 0;
      for (int j = 0; j < shared; ++j) {
        final int rank = right.mRanks[j] - 1;
        // A shared rank is needed only if it bounds inserted labels or
        // might itself occur in the next pattern's projected suffix.
        if (rank > 0 && mAnchors[rank - 1] == -1
            || rank + 1 < mAnchors.length && mAnchors[rank + 1] == -1
            || j >= right.mRanks.length - right.mTail) {
          tracked[used] = left.mRanks.length - shared + j;
          mAnchors[rank] = used++;
        }
      }
      mProjection = left.projection(Arrays.copyOf(tracked, used));
      for (int k = 1; k < mFreshBelow.length; ++k) {
        mFreshBelow[k] = mFreshBelow[k - 1] + (mAnchors[k - 1] == -1 ? 1 : 0);
      }
    }
  }

  private final List<Pattern> mPatterns = new ArrayList<>();
  private final List<List<List<Map<int[], Polynomial<Z>>>>> mRecent;
  private final List<Polynomial<Z>> mClusters = new ArrayList<>();
  private final List<Polynomial<Z>> mCounts = new ArrayList<>();
  private final int mDegree;
  private final IntUnaryOperator mLastColumn;
  private int mN;
  private int mColumn;

  /**
   * Count permutations with a fixed number of occurrences (zero for avoidance).
   * @param offset first permutation length
   * @param occurrences number of occurrences
   * @param patterns the consecutive patterns, written as permutations of 1 through their length
   */
  protected ConsecutivePatternSequence(final int offset, final int occurrences, final int[]... patterns) {
    this(offset, occurrences, null, patterns);
  }

  /**
   * Count permutations by length and number of occurrences, read by rows.
   * @param lastColumn index of the last column of each row
   * @param patterns the consecutive patterns, written as permutations of 1 through their length
   */
  protected ConsecutivePatternSequence(final IntUnaryOperator lastColumn, final int[]... patterns) {
    this(0, Integer.MAX_VALUE, lastColumn, patterns);
  }

  private ConsecutivePatternSequence(final int offset, final int degree, final IntUnaryOperator lastColumn, final int[]... patterns) {
    super(offset);
    mN = offset;
    mDegree = degree;
    mLastColumn = lastColumn;
    int longest = 0;
    for (final int[] ranks : patterns) {
      mPatterns.add(new Pattern(ranks));
      longest = Math.max(longest, ranks.length);
    }
    mRecent = new ArrayList<>(Collections.nCopies(longest, null));
    for (final Pattern left : mPatterns) {
      for (final Pattern right : mPatterns) {
        for (int k = 1; k < Math.min(left.mRanks.length, right.mRanks.length); ++k) {
          if (matches(left.mRanks, right.mRanks, k)) {
            left.mTail = Math.max(left.mTail, k);
          }
        }
      }
    }
    for (final Pattern right : mPatterns) {
      for (int j = 0; j < mPatterns.size(); ++j) {
        final Pattern left = mPatterns.get(j);
        for (int k = 1; k <= left.mTail && k < right.mRanks.length; ++k) {
          if (matches(left.mRanks, right.mRanks, k)) {
            right.mPredecessors.add(new Overlap(left, right, j, k));
          }
        }
      }
    }
    mClusters.add(RING.zero());
    mCounts.add(RING.one());
  }

  private static boolean matches(final int[] left, final int[] right, final int length) {
    final int start = left.length - length;
    for (int j = 0; j < length; ++j) {
      for (int k = j + 1; k < length; ++k) {
        if ((left[start + j] < left[start + k]) != (right[j] < right[k])) {
          return false;
        }
      }
    }
    return true;
  }

  private static Map<int[], Polynomial<Z>> ranks() {
    return new TreeMap<>(Arrays::compare);
  }

  // Merge the old cluster's ordered labels with the new pattern. Gaps
  // between shared labels have independent shuffle choices.
  private static final class RankShuffle {
    private final Map<int[], Polynomial<Z>> mCounts;
    private final int[] mTail;
    private final int[] mResult;
    private final Overlap mOverlap;
    private final int mOldSize;

    private RankShuffle(final Map<int[], Polynomial<Z>> counts, final int[] tail, final int[] result,
                        final Overlap overlap, final int oldSize) {
      mCounts = counts;
      mTail = tail;
      mResult = result;
      mOverlap = overlap;
      mOldSize = oldSize;
    }

    private void insert(final int[] anchors, final int start, final int low, final Z factor, final Polynomial<Z> weight) {
      if (start == mTail.length) {
        mCounts.merge(mResult.clone(), Z.ONE.equals(factor) ? weight : RING.multiply(weight, factor), RING::add);
        return;
      }
      int boundary = start;
      while (boundary < mTail.length && mOverlap.mAnchors[boundary] == -1) {
        ++boundary;
      }
      final int index = boundary == mTail.length ? -2 : mOverlap.mAnchors[boundary];
      final int high = boundary == mTail.length ? mOldSize : index < 0 ? 0 : anchors[index];
      shuffle(anchors, start, boundary, low, high, factor, weight);
    }

    private void shuffle(final int[] anchors, final int start, final int boundary, final int low,
                         final int high, final Z factor, final Polynomial<Z> weight) {
      int tracked = start;
      while (tracked < boundary && mTail[tracked] < 0) {
        ++tracked;
      }
      final int fresh = tracked - start;
      if (tracked == boundary) {
        final Z next = fresh == 0 ? factor : factor.multiply(Binomial.binomial(high - low + fresh, fresh));
        if (boundary < mTail.length && mTail[boundary] >= 0) {
          mResult[mTail[boundary]] = high + mOverlap.mFreshBelow[boundary];
        }
        insert(anchors, Math.min(mTail.length, boundary + 1), high + 1, next, weight);
      } else {
        for (int p = low; p <= high; ++p) {
          mResult[mTail[tracked]] = p + mOverlap.mFreshBelow[tracked];
          final Z next = fresh == 0 ? factor : factor.multiply(Binomial.binomial(p - low + fresh, fresh));
          shuffle(anchors, tracked + 1, boundary, p, high, next, weight);
        }
      }
    }
  }

  private List<Map<int[], Polynomial<Z>>> clusters(final Pattern pattern, final int n) {
    final int length = pattern.mRanks.length;
    final List<Map<int[], Polynomial<Z>>> projections = new ArrayList<>();
    for (final int[] positions : pattern.mProjections) {
      final Map<int[], Polynomial<Z>> current = ranks();
      projections.add(current);
      if (n >= length) {
        final int[] result = new int[positions.length];
        final int[] tail = new int[length];
        Arrays.fill(tail, -1);
        for (int j = 0; j < positions.length; ++j) {
          result[j] = pattern.mRanks[positions[j]] - 1;
          tail[result[j]] = j;
        }
        if (n == length) {
          current.put(result, RING.one());
        } else {
          for (final Overlap overlap : pattern.mPredecessors) {
            final int oldSize = n - overlap.mNewLength;
            final List<List<Map<int[], Polynomial<Z>>>> row = mRecent.get(oldSize % mRecent.size());
            if (row != null) {
              final RankShuffle shuffle = new RankShuffle(current, tail, result, overlap, oldSize);
              for (final Map.Entry<int[], Polynomial<Z>> e : row.get(overlap.mPrevious).get(overlap.mProjection).entrySet()) {
                if (!RING.zero().equals(e.getValue())) {
                  shuffle.insert(e.getKey(), 0, 0, Z.ONE, e.getValue());
                }
              }
            }
          }
        }
        current.replaceAll((key, count) -> RING.multiply(count, MARK, mDegree));
      }
    }
    return projections;
  }

  private void advance() {
    final int n = mCounts.size();
    final List<List<Map<int[], Polynomial<Z>>>> recent = new ArrayList<>();
    Polynomial<Z> clusters = RING.zero();
    for (final Pattern pattern : mPatterns) {
      final List<Map<int[], Polynomial<Z>>> projections = clusters(pattern, n);
      recent.add(projections);
      for (final Polynomial<Z> count : projections.get(0).values()) {
        clusters = RING.add(clusters, count);
      }
    }
    mRecent.set(n % mRecent.size(), recent);
    mClusters.add(clusters);
    // P(t,z) = 1 / (1 - z - C(t-1,z)), with binomial convolution
    // because z is exponential.
    Polynomial<Z> count = RING.multiply(mCounts.get(n - 1), Z.valueOf(n));
    Z binomial = Z.valueOf(n);
    for (int k = 2; k <= n; ++k) {
      binomial = binomial.multiply(n - k + 1).divide(k);
      if (!RING.zero().equals(mClusters.get(k))) {
        final Polynomial<Z> product = RING.multiply(mClusters.get(k), mCounts.get(n - k), mDegree);
        count = RING.add(count, RING.multiply(product, binomial));
      }
    }
    mCounts.add(count);
  }

  @Override
  public Z next() {
    while (mCounts.size() <= mN) {
      advance();
    }
    if (mLastColumn == null) {
      return mCounts.get(mN++).coeff(mDegree);
    }
    final Z res = mCounts.get(mN).coeff(mColumn);
    if (++mColumn > mLastColumn.applyAsInt(mN)) {
      ++mN;
      mColumn = 0;
    }
    return res;
  }
}
