package irvine.oeis;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;

/**
 * Counts set partitions whose restricted growth words satisfy a recent-block bound.
 * @author Gregory Morse
 */
public class RecentBlockPartitions extends Sequence0 {

  private final int mWindow;
  private int mN = -1;
  private Z[][][] mCounts = {{{Z.ONE}}};
  private Layer mLayer;

  /**
   * Construct the sequence.
   * @param window number of preceding positions that can witness the bound
   */
  protected RecentBlockPartitions(final int window) {
    mWindow = window;
    if (window >= 4 && window <= 8) {
      mLayer = Layer.empty(window);
    }
  }

  private static Z add(final Z a, final Z b) {
    return a == null ? b : b == null ? a : a.add(b);
  }

  private Z shortWindow() {
    if (mN == 0) {
      return Z.ONE;
    }
    final Z[] diagonal = new Z[mN + 2];
    final Z[][] marginal = new Z[mN][];
    final Z[][][] next = new Z[mN + 1][][];
    for (int a = 0; a <= mN; ++a) {
      next[a] = new Z[a + 1][];
      if (a < mN) {
        marginal[a] = new Z[mWindow == 2 ? 1 : a + 1];
      }
    }
    for (int a = 0; a < mN; ++a) {
      for (int b = 0; b <= a; ++b) {
        final Z[] values = mCounts[a][b];
        if (values != null) {
          Z sum = null;
          for (int c = 0; c < values.length; ++c) {
            final Z value = values[c];
            sum = add(sum, value);
            marginal[b][c] = add(marginal[b][c], value);
          }
          if (sum != null) {
            // Choosing j >= b produces the all-j state.
            final int lo = Math.max(1, b);
            diagonal[lo] = add(diagonal[lo], sum);
            diagonal[a + 2] = add(diagonal[a + 2], sum.negate());
          }
        }
      }
    }
    Z total = Z.ZERO;
    Z diag = Z.ZERO;
    for (int a = 1; a <= mN; ++a) {
      diag = add(diag, diagonal[a]);
      if (!diag.isZero()) {
        next[a][a] = new Z[mWindow == 2 ? 1 : a + 1];
        next[a][a][mWindow == 2 ? 0 : a] = diag;
        total = total.add(diag);
      }
    }
    for (int b = 1; b < mN; ++b) {
      if (mWindow == 2) {
        final Z count = marginal[b][0];
        if (count != null) {
          for (int j = 1; j < b; ++j) {
            next[b][j] = new Z[] {count};
          }
          total = total.add(count.multiply(b - 1));
        }
      } else {
        Z prefix = marginal[b][0];
        for (int c = 1; c <= b; ++c) {
          final Z count = marginal[b][c];
          prefix = add(prefix, count);
          if (count != null || c < b && prefix != null) {
            if (next[b][c] == null) {
              next[b][c] = new Z[c + 1];
            }
            if (c < b && prefix != null) {
              // The old third maximum is at most c, so the two
              // rightmost maxima become c together.
              next[b][c][c] = prefix;
              total = total.add(prefix);
            }
            if (count != null) {
              Arrays.fill(next[b][c], 1, c, count);
              total = total.add(count.multiply(c - 1));
            }
          }
        }
      }
    }
    mCounts = next;
    return total;
  }

  private static final class SuffixCounter {
    private final int mWindow;
    private final int mBits;
    private final ArrayList<Map<Object, Z>> mCache = new ArrayList<>();
    private final Z[][] mUnrestricted;

    private SuffixCounter(final int n, final int window) {
      mWindow = window;
      mBits = 32 - Integer.numberOfLeadingZeros(n);
      mUnrestricted = new Z[n + 1][n + 1];
      for (int r = 0; r <= n; ++r) {
        mCache.add(new HashMap<>());
      }
    }

    private Z unrestricted(final int r, final int h) {
      if (mUnrestricted[r][h] == null) {
        Z total = Z.ZERO;
        for (int k = 0; k <= r; ++k) {
          total = total.add(Binomial.binomial(r, k).multiply(Functions.BELL.z(k)).multiply(Z.valueOf(h).pow(r - k)));
        }
        mUnrestricted[r][h] = total;
      }
      return mUnrestricted[r][h];
    }

    private Object key(final int[] suffix) {
      if ((long) suffix.length * mBits > 63) {
        return Arrays.toString(suffix);
      }
      long key = 0;
      for (final int value : suffix) {
        key = (key << mBits) | value;
      }
      return key;
    }

    private Z count(final int r, final int[] suffix) {
      final int max = suffix[0];
      if (r == 1) {
        return Z.valueOf(max + 1L);
      }
      if (r <= mWindow) {
        return shortHorizon(r, suffix);
      }
      final Map<Object, Z> cache = mCache.get(r);
      final Object key = key(suffix);
      final Z saved = cache.get(key);
      if (saved != null) {
        return saved;
      }
      final int[] next = new int[Math.min(r - 1, mWindow)];
      Z total = Z.ZERO;
      for (int j = 1; j <= max + 1; ++j) {
        for (int k = 0; k < next.length; ++k) {
          next[k] = k + 1 < suffix.length ? Math.max(suffix[k + 1], j) : j;
        }
        total = total.add(count(r - 1, next));
      }
      cache.put(key, total);
      return total;
    }

    private Z shortHorizon(final int r, final int[] suffix) {
      if (suffix[r - 1] == suffix[0]) {
        return unrestricted(r, suffix[0]);
      }
      // Split at the first time the new running maximum reaches the
      // nonincreasing old bound. The remaining extension is unrestricted.
      Z total = Z.ZERO;
      for (int t = 0; t < r; ++t) {
        final int h = suffix[t];
        if (t > 0) {
          for (int q = Math.max(1, h); q < suffix[t - 1]; ++q) {
            final Z words = Z.valueOf(q).pow(t).subtract(Z.valueOf(q - 1L).pow(t));
            total = total.add(words.multiply(unrestricted(r - t, q)));
          }
        }
        if (h > 0) {
          final Z words = Z.valueOf(h - 1L).pow(t);
          total = total.add(words.multiply(unrestricted(r - t - 1, h).add(unrestricted(r - t - 1, h + 1))));
        }
      }
      return total.add(Z.valueOf(Math.max(0, suffix[r - 1] - 1)).pow(r));
    }
  }

  private static final class Layer {
    private Z mTotal = Z.ZERO;
    private Layer[] mBranches;
    private final int mDepth;
    private final int mBound;
    private Z mLow;
    private Z mEqual;
    private Layer mEnd;

    private Layer(final int depth, final int bound) {
      mDepth = depth;
      mBound = bound;
      if (depth > 3) {
        mBranches = new Layer[bound + 1];
      }
    }

    private static Layer empty(final int depth) {
      final Layer initial = new Layer(depth, 0);
      initial.mTotal = Z.ONE;
      if (depth == 1) {
        initial.mEqual = Z.ONE;
      } else if (depth <= 3) {
        initial.mEnd = empty(depth - 1);
      } else {
        initial.mBranches[0] = empty(depth - 1);
      }
      return initial;
    }

    private Layer branch(final int j) {
      if (mDepth == 2) {
        return j == mBound ? mEnd : j > 0 && j < mBound && mLow != null ? leaf(mLow, j, mLow.multiply(j)) : null;
      }
      if (mDepth == 3) {
        if (j == mBound) {
          return mEnd;
        }
        if (j <= 0 || j >= mBound || mLow == null) {
          return null;
        }
        final Layer result = new Layer(2, j);
        result.mLow = mLow;
        result.mEnd = leaf(mLow.multiply(j), j, mLow.multiply((long) j * j));
        result.mTotal = mLow.multiply(3L * j * (j - 1) + 1);
        return result;
      }
      return mBranches == null || j >= mBranches.length ? null : mBranches[j];
    }

    private Z count(final int j) {
      return j == mBound ? mEqual : j > 0 && j < mBound ? mLow : null;
    }

    private static Layer merge(final Layer a, final Layer b) {
      if (a == null || b == null) {
        return a == null ? b : a;
      }
      a.mTotal = a.mTotal.add(b.mTotal);
      if (b.mDepth <= 3) {
        if (a.mBound != b.mBound) {
          throw new IllegalStateException("Incompatible tail widths");
        }
        a.mLow = add(a.mLow, b.mLow);
        if (b.mDepth == 1) {
          a.mEqual = add(a.mEqual, b.mEqual);
        } else {
          a.mEnd = merge(a.mEnd, b.mEnd);
        }
      } else {
        if (a.mBranches.length < b.mBranches.length) {
          a.mBranches = Arrays.copyOf(a.mBranches, b.mBranches.length);
        }
        for (int j = 0; j < b.mBranches.length; ++j) {
          a.mBranches[j] = merge(a.mBranches[j], b.mBranches[j]);
        }
      }
      return a;
    }

    private static Layer leaf(final Z mass, final int bound, final Z equal) {
      final Z sum = add(mass == null ? null : mass.multiply(bound - 1), equal);
      if (sum == null || sum.isZero()) {
        return null;
      }
      final Layer result = new Layer(1, bound);
      result.mTotal = sum;
      // Every last coordinate strictly below its predecessor has the
      // same weight. Store the range once rather than materializing it.
      result.mLow = mass;
      result.mEqual = equal;
      return result;
    }

    private static Layer emit(final Layer prefix, final int depth, final int bound, final Z equal) {
      if (prefix == null && (equal == null || equal.isZero())) {
        return null;
      }
      if (depth == 1) {
        return leaf(null, bound, equal);
      }
      final Layer result = new Layer(depth, bound);
      if (depth == 2) {
        // For each j strictly below bound the last two coordinates have
        // total (2*j-1)*low. The entire range sums to (bound-1)^2*low.
        result.mLow = prefix == null ? null : prefix.mLow;
        result.mEnd = leaf(prefix == null ? null : prefix.count(bound), bound, equal);
        if (result.mLow != null) {
          result.mTotal = result.mLow.multiply((bound - 1L) * (bound - 1L));
        }
        if (result.mEnd != null) {
          result.mTotal = result.mTotal.add(result.mEnd.mTotal);
        }
        return result.mTotal.isZero() ? null : result;
      }
      if (depth == 3) {
        // The corresponding range of last triples has weight
        // j^3 - (j-1)^3 for each j below bound.
        result.mLow = prefix == null ? null : prefix.mLow;
        result.mEnd = emit(prefix == null ? null : prefix.branch(bound), 2, bound, equal);
        if (result.mLow != null) {
          result.mTotal = result.mLow.multiply(Z.valueOf(bound - 1).pow(3));
        }
        if (result.mEnd != null) {
          result.mTotal = result.mTotal.add(result.mEnd.mTotal);
        }
        return result.mTotal.isZero() ? null : result;
      }
      final Layer zero = prefix == null ? null : prefix.branch(0);
      Z cumulative = zero == null ? null : zero.mTotal;
      for (int j = prefix == null ? bound : 1; j <= bound; ++j) {
        final Layer child = prefix == null ? null : prefix.branch(j);
        cumulative = add(cumulative, child == null ? null : child.mTotal);
        final Layer emitted = emit(child, depth - 1, j, j == bound ? equal : cumulative);
        if (emitted != null) {
          result.mBranches[j] = emitted;
          result.mTotal = result.mTotal.add(emitted.mTotal);
        }
      }
      return result.mTotal.isZero() ? null : result;
    }
  }

  private Z mediumWindow() {
    if (mN == 0) {
      return Z.ONE;
    }
    final Z[] diagonal = new Z[mN + 2];
    final Layer[] marginal = new Layer[mN];
    for (int a = 0; a < mLayer.mBranches.length; ++a) {
      final Layer head = mLayer.branch(a);
      if (head != null) {
        for (int b = 0; b <= head.mBound; ++b) {
          final Layer tail = head.branch(b);
          if (tail != null) {
            final int lo = Math.max(1, b);
            diagonal[lo] = add(diagonal[lo], tail.mTotal);
            diagonal[a + 2] = add(diagonal[a + 2], tail.mTotal.negate());
            // All subtrees merged at this coordinate have the same bound.
            marginal[b] = Layer.merge(marginal[b], tail);
          }
        }
      }
    }
    final Layer next = new Layer(mWindow, mN);
    Z allEqual = Z.ZERO;
    for (int j = 1; j <= mN; ++j) {
      allEqual = add(allEqual, diagonal[j]);
      // Entries above j stay unchanged; every other tail entry becomes j.
      final Layer child = Layer.emit(j < mN ? marginal[j] : null, mWindow - 1, j, allEqual);
      if (child != null) {
        next.mBranches[j] = child;
        next.mTotal = next.mTotal.add(child.mTotal);
      }
    }
    mLayer = next;
    return next.mTotal;
  }

  /**
   * Count qualifying partitions for the specified window.
   * @param n number of elements
   * @param window lookback length
   * @return count of partitions
   */
  public static Z a(final int n, final int window) {
    if (window == 0) {
      return Z.ONE;
    }
    if (window == 1) {
      return Functions.CATALAN.z(n);
    }
    if (n <= window + 2L) {
      return Functions.BELL.z(n);
    }
    if (window <= 8) {
      final RecentBlockPartitions sequence = new RecentBlockPartitions(window);
      sequence.skip(n);
      return sequence.next();
    }
    return new SuffixCounter(n, window).count(n, new int[window]);
  }

  /**
   * Count partitions whose smallest valid window equals k.
   * @param n number of elements
   * @param k lookback length
   * @return count
   */
  public static Z minimal(final int n, final int k) {
    return k == 0 ? Z.ONE : a(n, k).subtract(a(n, k - 1));
  }

  @Override
  public Z next() {
    ++mN;
    if (mWindow == 2 || mWindow == 3) {
      return shortWindow();
    }
    return mWindow >= 4 && mWindow <= 8 ? mediumWindow() : a(mN, mWindow);
  }
}
