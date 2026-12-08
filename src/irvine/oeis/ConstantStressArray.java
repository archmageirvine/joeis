package irvine.oeis;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import irvine.math.z.Z;

/**
 * Counts rectangles with a prescribed absolute difference between the two diagonal
 * sums of each 2 by 2 block, when twice that difference exceeds the entry bound.
 * @author Gregory Morse
 */
public final class ConstantStressArray {

  private static final int CACHED_TRANSITIONS = 8192;
  private static final int CACHED_WALKS = 8192;
  private static final int CACHED_GRAPHS = 32768;
  private final int mSize;
  private final int mFull;
  private final int mUnusedBits;
  private final long[][][] mShift;
  private final Map<Long, long[]> mSuccessors = new HashMap<>();
  private final Map<Long, Walk> mWalks = new LinkedHashMap<>(16, 0.75f, true);
  private final Map<Integer, Map<Long, Z>> mLayers = new LinkedHashMap<>(16, 0.75f, true);
  private final long mInitial;
  private int mCached = 0;
  private int mWidth = 1;
  private Map<Long, Z> mLayer;

  /**
   * Set the block rule.
   * @param bound maximum entry, at most seven
   * @param stress absolute difference, strictly greater than half the bound and at most the bound
   * @param tilted whether orthogonally adjacent entries must be distinct
   */
  public ConstantStressArray(final int bound, final int stress, final boolean tilted) {
    if (bound < 1 || bound > 7 || stress <= bound / 2 || stress > bound) {
      throw new IllegalArgumentException();
    }
    mSize = bound + 1;
    mFull = (1 << mSize) - 1;
    mUnusedBits = Long.SIZE - mSize * mSize;
    final int mod = stress * 2;
    mShift = new long[mod][mSize][1 << mSize];
    long initial = 0;
    for (int d = 0; d < mod; ++d) {
      for (int a = 0; a < mSize; ++a) {
        final long[] images = new long[mSize];
        final int u = (a + d) % mod;
        for (int b = 0; b < mSize; ++b) {
          if (!tilted || a != b) {
            initial |= 1L << (a * mSize + b);
            final int v = (b + d + stress) % mod;
            if (u < mSize && v < mSize && Math.abs(v - u - b + a) == stress
              && (!tilted || (u != v && a != u && b != v))) {
              images[b] = 1L << (u * mSize + v);
            }
          }
        }
        for (int b = 1; b <= mFull; ++b) {
          mShift[d][a][b] = mShift[d][a][b & (b - 1)] | images[Integer.numberOfTrailingZeros(b)];
        }
      }
    }
    mInitial = initial;
    mLayer = Map.of(initial, Z.ONE);
  }

  private long canonical(final long graph) {
    final long reflected = Long.reverse(graph) >>> mUnusedBits;
    return Long.compareUnsigned(graph, reflected) <= 0 ? graph : reflected;
  }

  private int row(final long graph, final int a) {
    return (int) (graph >>> (a * mSize)) & mFull;
  }

  private long component(final long graph) {
    int rows = 1 << (Long.numberOfTrailingZeros(graph) / mSize);
    int used = 0;
    int columns = 0;
    long part = 0;
    while (used != rows) {
      final int a = Integer.numberOfTrailingZeros(rows & ~used);
      used |= 1 << a;
      final int row = row(graph, a);
      part |= (long) row << (a * mSize);
      if ((columns | row) != columns) {
        columns |= row;
        for (int b = 0; b < mSize; ++b) {
          if ((columns & row(graph, b)) != 0) {
            rows |= 1 << b;
          }
        }
      }
    }
    return part;
  }

  private long[] next(final long graph) {
    final long[] prior = mSuccessors.get(graph);
    if (prior != null) {
      return prior;
    }
    final long[] images = new long[mShift.length * mSize];
    int k = 0;
    // The row gaps of the two phases differ by stress modulo twice stress.
    // Each phase has at most one entry in the allowed range for a given residue.
    // Hence advancing a column merely filters and relabels this adjacency graph.
    for (final long[][] shift : mShift) {
      long image = 0;
      for (int a = 0; a < mSize; ++a) {
        image |= shift[a][row(graph, a)];
      }
      // Future steps can remove edges but cannot merge disconnected components.
      while (image != 0) {
        final long part = component(image);
        images[k++] = canonical(part);
        image ^= part;
      }
    }
    final long[] result = Arrays.copyOf(images, k);
    if (mSuccessors.size() < CACHED_TRANSITIONS) {
      mSuccessors.put(graph, result);
    }
    return result;
  }

  private Map<Long, Z> advance(final Map<Long, Z> layer) {
    final Map<Long, Z> out = new HashMap<>();
    for (final Map.Entry<Long, Z> e : layer.entrySet()) {
      for (final long graph : next(e.getKey())) {
        out.merge(graph, e.getValue(), Z::add);
      }
    }
    return out;
  }

  private void retain(final int width, final Map<Long, Z> layer) {
    if (layer.size() <= CACHED_GRAPHS) {
      while (mCached + layer.size() > CACHED_GRAPHS || mLayers.size() >= 32) {
        final int old = mLayers.keySet().iterator().next();
        mCached -= mLayers.remove(old).size();
      }
      mLayers.put(width, layer);
      mCached += layer.size();
    }
  }

  private Map<Long, Z> layer(final int width) {
    if (width >= mWidth) {
      while (mWidth < width) {
        mLayer = advance(mLayer);
        ++mWidth;
        if (!mLayers.containsKey(mWidth)) {
          retain(mWidth, mLayer);
        }
      }
      return mLayer;
    }
    final Map<Long, Z> cached = mLayers.get(width);
    if (cached != null) {
      return cached;
    }
    int start = 1;
    for (final int w : mLayers.keySet()) {
      if (w < width && w > start) {
        start = w;
      }
    }
    Map<Long, Z> layer = start == 1 ? Map.of(mInitial, Z.ONE) : mLayers.get(start);
    for (int w = start; w < width; ++w) {
      layer = advance(layer);
    }
    retain(width, layer);
    return layer;
  }

  private final class Walk {
    private final int[][] mNeighbors = new int[2][mSize];
    private final List<Z> mCounts = new ArrayList<>();
    private Z[] mValues = new Z[mSize];

    private Walk(final long graph) {
      for (int a = 0; a < mSize; ++a) {
        final int row = row(graph, a);
        mNeighbors[1][a] = row;
        for (int bits = row; bits != 0; bits &= bits - 1) {
          mNeighbors[0][Integer.numberOfTrailingZeros(bits)] |= 1 << a;
        }
      }
      Arrays.fill(mValues, Z.ONE);
    }

    private Z count(final int height) {
      while (mCounts.size() < height - 1) {
        final Z[] next = new Z[mSize];
        final int[] neighbors = mNeighbors[mCounts.size() & 1];
        Z total = Z.ZERO;
        for (int a = 0; a < mSize; ++a) {
          Z count = Z.ZERO;
          for (int row = neighbors[a]; row != 0; row &= row - 1) {
            count = count.add(mValues[Integer.numberOfTrailingZeros(row)]);
          }
          next[a] = count;
          total = total.add(count);
        }
        mValues = next;
        mCounts.add(total);
      }
      return mCounts.get(height - 2);
    }
  }

  private Walk walk(final long graph) {
    Walk walk = mWalks.get(graph);
    if (walk == null) {
      if (mWalks.size() >= CACHED_WALKS) {
        mWalks.remove(mWalks.keySet().iterator().next());
      }
      walk = new Walk(graph);
      mWalks.put(graph, walk);
    }
    return walk;
  }

  /**
   * Count rectangles with at least two rows and columns.
   * @param rows number of rows
   * @param cols number of columns
   * @return the number of rectangles
   */
  public Z count(final int rows, final int cols) {
    final int width = Math.min(rows, cols);
    final int height = Math.max(rows, cols);
    if (width < 2) {
      throw new IllegalArgumentException();
    }
    Z total = Z.ZERO;
    // For a fixed gap word, an array is an alternating walk starting on the left.
    for (final Map.Entry<Long, Z> e : layer(width).entrySet()) {
      total = total.add(e.getValue().multiply(walk(e.getKey()).count(height)));
    }
    return total;
  }

  /**
   * Count squares of side n+1.
   * @param n sequence index
   * @return the number of squares
   */
  public Z square(final long n) {
    final int side = Math.toIntExact(n + 1);
    return count(side, side);
  }
}
