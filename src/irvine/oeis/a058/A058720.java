package irvine.oeis.a058;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import irvine.math.MemoryFunctionInt2;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a056.A056642;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A058720 Triangle T(n,k) giving the number of simple matroids of rank k on n labeled points (n &gt;= 2, 2 &lt;= k &lt;= n).
 * @author Gregory Morse
 */
public class A058720 extends BaseTriangle {

  // A single-element extension of the same rank is specified by the
  // modular cut of flats whose closure contains the new element.
  private static final class Extensions {
    private final int[] mRank;
    private final int[] mClosure;
    private final int[][] mBelow;
    private final int[] mFlats;
    private final boolean[] mChosen;
    private final int[] mUsed;
    private final int mLeft;
    private final int mGoal;
    private Z mCount = Z.ZERO;
    private long mLeaves = 0;

    private Extensions(final int[] rank, final int left, final int goal) {
      mRank = rank;
      mGoal = goal;
      mLeft = left;
      final int top = rank.length - 1;
      mClosure = new int[top + 1];
      mChosen = new boolean[top + 1];
      mChosen[top] = true;
      mUsed = new int[top + 1];
      mBelow = new int[top][];
      final int[] flats = new int[top];
      int len = 0;
      for (int s = 0; s <= top; ++s) {
        int cl = s;
        for (int b = 1; b <= top; b <<= 1) {
          if (rank[s | b] == rank[s]) {
            cl |= b;
          }
        }
        mClosure[s] = cl;
        if (s == cl && s != top) {
          if (rank[s] >= 2) {
            final int[] lower = new int[len];
            int k = 0;
            for (int i = 0; i < len; ++i) {
              final int t = flats[i];
              if ((t & s) == t && rank[t] + 1 == rank[s]) {
                lower[k++] = t;
              }
            }
            mBelow[s] = Arrays.copyOf(lower, k);
          }
          flats[len++] = s;
        }
      }
      mFlats = Arrays.stream(flats, 0, len).filter(s -> rank[s] >= 2).toArray();
    }

    private void search(final int i) {
      if (i == mFlats.length) {
        if (mLeft == 1) {
          mLeaves = Math.incrementExact(mLeaves);
        } else {
          final int[] next = Arrays.copyOf(mRank, 2 * mRank.length);
          for (int j = 0; j < mRank.length; ++j) {
            next[j + mRank.length] = mRank[j] + (mChosen[mClosure[j]] ? 0 : 1);
          }
          mCount = mCount.add(extend(next, mLeft - 1, mGoal));
        }
        return;
      }
      // Upward closure forces each cover of a chosen flat. Conversely
      // an unchosen flat can have at most one chosen cover (the local
      // modular-cut condition). Skip rank 0 and 1 to preserve simplicity.
      final int f = mFlats[i];
      boolean forced = false;
      boolean blocked = false;
      for (final int t : mBelow[f]) {
        forced |= mChosen[t];
        blocked |= !mChosen[t] && mUsed[t] != 0;
      }
      if (!forced) {
        search(i + 1);
      }
      if (!blocked) {
        mChosen[f] = true;
        for (final int t : mBelow[f]) {
          ++mUsed[t];
        }
        search(i + 1);
        for (final int t : mBelow[f]) {
          --mUsed[t];
        }
        mChosen[f] = false;
      }
    }
  }

  private static Z extend(final int[] rank, final int left, final int goal) {
    final int r = rank[rank.length - 1];
    if (r + left == goal) {
      return Z.ONE;
    }
    Z sum = Z.ZERO;
    if (r < goal) {
      // The new element is a coloop.
      final int[] next = Arrays.copyOf(rank, 2 * rank.length);
      for (int j = 0; j < rank.length; ++j) {
        next[j + rank.length] = rank[j] + 1;
      }
      sum = extend(next, left - 1, goal);
    }
    final Extensions e = new Extensions(rank, left, goal);
    e.search(0);
    return sum.add(e.mCount).add(e.mLeaves);
  }

  private final A056642 mSpaces = new A056642();
  private final List<Z> mLines = new ArrayList<>();
  private final MemoryFunctionInt2<Z> mSimple = new MemoryFunctionInt2<>() {
    @Override
    protected Z compute(final int n, final int k) {
      if (n == k) {
        return Z.ONE;
      }
      if (k < 2) {
        return Z.ZERO;
      }
      if (k == 2) {
        return Z.ONE;
      }
      if (k == 3) {
        while (mLines.size() < n) {
          mLines.add(mSpaces.next().subtract(1));
        }
        return mLines.get(n - 1);
      }
      if (k > n - k) {
        // Duality for all matroids, then remove loops and parallel classes.
        return count(n, n - k, true).subtract(transform(n, k, 1, n - 1));
      }
      if (n >= 31) {
        throw new UnsupportedOperationException();
      }
      return extend(new int[] {0, 1, 1, 2}, n - 2, k);
    }
  };

  private Z transform(final int n, final int k, final int extra, final int limit) {
    Z sum = Z.ZERO;
    for (int j = k; j <= limit; ++j) {
      sum = sum.add(mSimple.get(j, k).multiply(Functions.STIRLING2.z(n + extra, j + extra)));
    }
    return sum;
  }

  // Parallel classes form a partition. A distinguished extra point
  // marks the block of loops if these are allowed.
  Z count(final int n, final int k, final boolean loops) {
    return transform(n, k, loops ? 1 : 0, n);
  }

  protected A058720(final int start) {
    super(start, start, start);
  }

  /** Construct the sequence. */
  public A058720() {
    this(2);
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    return mSimple.get(n, k);
  }
}
