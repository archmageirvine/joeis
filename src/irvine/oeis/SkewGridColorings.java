package irvine.oeis;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import irvine.math.z.Z;

/**
 * Graph colorings of rectangular arrays with horizontal and antidiagonal edges.
 * @author Gregory Morse
 */
public class SkewGridColorings extends Sequence1 {

  /** A regular graph with consistently labeled edges under a free group of symmetries. */
  protected static final class Target {
    private final int[][] mEdges;
    private final int mTypes;
    private final boolean mFaces;

    private Target(final int[][] edges, final int types) {
      this(edges, types, false);
    }

    private Target(final int[][] edges, final int types, final boolean faces) {
      mFaces = faces;
      mEdges = edges;
      mTypes = types;
    }
  }

  /** Cube: the three edge labels flip individual bits. */
  protected static Target cube() {
    final int[][] edges = new int[8][3];
    for (int i = 0; i < edges.length; ++i) {
      for (int j = 0; j < 3; ++j) {
        edges[i][j] = i ^ (1 << j);
      }
    }
    return new Target(edges, 1);
  }

  /** Three opposite pairs of cube faces, with two choices per pair. */
  protected static Target facePairs() {
    return new Target(new int[][] {{1, 2}, {2, 0}, {0, 1}}, 1, true);
  }

  /** Generalized Petersen graph, modulo rotations of the two rims. */
  protected static Target petersen(final int n, final int step) {
    final int[][] edges = new int[2 * n][3];
    for (int i = 0; i < edges.length; ++i) {
      final int delta = (i & 1) == 0 ? 2 : 2 * step;
      edges[i][0] = (i + delta) % edges.length;
      edges[i][1] = (i + edges.length - delta) % edges.length;
      edges[i][2] = i ^ 1;
    }
    return new Target(edges, step == 1 ? 1 : 2);
  }

  /** Icosahedron, using cyclic coordinate permutations and even sign changes. */
  protected static Target icosahedron() {
    // At (0, 1, phi), the five neighbors are (0, -1, phi),
    // (+/-1, phi, 0) and (+/-phi, 0, 1). The sign of a zero coordinate
    // is chosen to keep the total number of sign changes even.
    final int[] signs = {0, 3, 5, 6};
    final int[][] edges = new int[12][5];
    for (int r = 0; r < 3; ++r) {
      for (int j = 0; j < signs.length; ++j) {
        final int v = 4 * r + j;
        final int flipOne = (1 << r) | (1 << ((r + 1) % 3));
        final int flipPhi = (1 << r) | (1 << ((r + 2) % 3));
        edges[v][0] = 4 * r + Arrays.binarySearch(signs, signs[j] ^ flipOne);
        edges[v][1] = 4 * ((r + 2) % 3) + j;
        edges[v][2] = 4 * ((r + 2) % 3) + Arrays.binarySearch(signs, signs[j] ^ flipPhi);
        edges[v][3] = 4 * ((r + 1) % 3) + j;
        edges[v][4] = 4 * ((r + 1) % 3) + Arrays.binarySearch(signs, signs[j] ^ flipOne);
      }
    }
    return new Target(edges, 1);
  }

  private final int mDegree;
  private final int mTypes;
  private final int[][] mNext;
  private final int[][] mIncoming;
  private final int[][][] mPairs;
  private final int mOrder;
  private final int mWidth;
  private final boolean mFixed;
  private final boolean mFaces;
  private final List<Strip> mRows = new ArrayList<>();
  private final int[][] mEdges;
  private final List<Columns> mColumns = new ArrayList<>();
  private int mN;
  private int mK;

  /**
   * Construct the array.
   * @param target graph of allowed adjacent values
   * @param width positive for a fixed number of columns, negative for fixed rows, 0 for squares, -1 for antidiagonals
   * @param fixed whether the first value is fixed, for vertex-transitive targets
   */
  protected SkewGridColorings(final Target target, final int width, final boolean fixed) {
    mEdges = target.mEdges;
    mWidth = width;
    mFixed = fixed;
    mOrder = target.mEdges.length;
    mFaces = target.mFaces;
    mTypes = target.mTypes;
    mDegree = target.mEdges[0].length;
    mNext = new int[mTypes][mDegree];
    mIncoming = new int[mTypes][mDegree];
    mPairs = new int[mTypes][][];
    final int[] in = new int[mTypes];
    for (int a = 0; a < mTypes; ++a) {
      // Two-step walks with common endpoints differ only at the pivot.
      final int[][] groups = new int[mOrder][mDegree];
      final int[] sizes = new int[mOrder];
      for (int i = 0; i < mDegree; ++i) {
        final int v = target.mEdges[a][i];
        final int b = v % mTypes;
        mNext[a][i] = b;
        mIncoming[b][in[b]++] = a * mDegree + i;
        for (int j = 0; j < mDegree; ++j) {
          final int u = target.mEdges[v][j];
          groups[u][sizes[u]++] = i * mDegree + j;
        }
      }
      final List<int[]> changes = new ArrayList<>();
      for (int u = 0; u < mOrder; ++u) {
        if (sizes[u] > 1) {
          changes.add(Arrays.copyOf(groups[u], sizes[u]));
        }
      }
      mPairs[a] = changes.toArray(new int[0][]);
    }
  }

  private final class Strip {
    private final int mLength;
    private final List<Z> mTotals = new ArrayList<>();
    private final Z[] mCounts;

    private Strip(final int width) {
      mLength = width - 1;
      int size = mTypes;
      for (int j = 0; j < mLength; ++j) {
        size = Math.multiplyExact(size, mDegree);
      }
      mCounts = new Z[size];
      Arrays.fill(mCounts, Z.ONE);
      mTotals.add(mCounts[0].multiply(size).multiply(mOrder / mTypes));
    }

    private void pivot(final int prefix, final int a, final int depth, final int span, final int level) {
      if (depth < level) {
        final int block = span / mDegree;
        for (int i = 0; i < mDegree; ++i) {
          pivot(prefix + i * block, mNext[a][i], depth + 1, block, level);
        }
        return;
      }
      final int len = span / (mDegree * mDegree);
      for (final int[] group : mPairs[a]) {
        for (int j = prefix; j < prefix + len; ++j) {
          Z sum = mCounts[j + group[0] * len];
          for (int i = 1; i < group.length; ++i) {
            sum = sum.add(mCounts[j + group[i] * len]);
          }
          for (final int i : group) {
            mCounts[j + i * len] = sum;
          }
        }
      }
    }

    private void sweep(final int level) {
      final int span = mCounts.length / mTypes;
      for (int a = 0; a < mTypes; ++a) {
        pivot(a * span, a, 0, span, level);
      }
    }

    private void first() {
      final int span = mCounts.length / (mTypes * mDegree);
      final Z[] sums = new Z[mTypes * span];
      int pos = 0;
      for (final int[] group : mIncoming) {
        for (int j = 0; j < span; ++j) {
          Z sum = Z.ZERO;
          for (final int i : group) {
            sum = sum.add(mCounts[i * span + j]);
          }
          sums[pos++] = sum;
        }
      }
      pos = 0;
      for (final int[] group : mIncoming) {
        for (final int i : group) {
          System.arraycopy(sums, pos, mCounts, i * span, span);
        }
        pos += span;
      }
    }

    private Z count(final int n) {
      while (mTotals.size() < n) {
        first();
        for (int j = 0; j < mLength - 1; ++j) {
          sweep(j);
        }
        for (int j = 0; j < mCounts.length; j += mDegree) {
          Z sum = Z.ZERO;
          for (int i = 0; i < mDegree; ++i) {
            sum = sum.add(mCounts[j + i]);
          }
          Arrays.fill(mCounts, j, j + mDegree, sum);
        }
        Z total = Z.ZERO;
        for (final Z v : mCounts) {
          total = total.add(v);
        }
        mTotals.add(total.multiply(mOrder / mTypes));
      }
      return mTotals.get(n - 1);
    }
  }

  // A column is a walk in the graph of two-step reachability. Multiple
  // ways of taking a two-step walk are summed, not stored as separate states.
  private final class Columns {
    private final int mHeight;
    private final int mRadix;
    private final int[][] mSkip;
    private final int[][] mStart;
    private final int[][][] mMiddle;
    private final int[][][] mEnd;
    private final List<Z> mTotals = new ArrayList<>();
    private Z[] mValues;

    private Columns(final int height) {
      mHeight = height;
      mSkip = new int[mOrder][mOrder];
      final int[][] index = new int[mOrder][mOrder];
      int radix = 0;
      for (int a = 0; a < mOrder; ++a) {
        Arrays.fill(index[a], -1);
        Arrays.fill(mSkip[a], -1);
        int size = 0;
        for (final int b : mEdges[a]) {
          for (final int c : mEdges[b]) {
            if (index[a][c] == -1) {
              index[a][c] = size;
              mSkip[a][size++] = c;
            }
          }
        }
        radix = Math.max(radix, size);
      }
      mRadix = radix;
      mStart = new int[mTypes * mDegree][mDegree];
      mMiddle = new int[mTypes][radix * mDegree][];
      mEnd = new int[mTypes][radix][];
      for (int a = 0; a < mTypes; ++a) {
        for (int i = 0; i < mDegree; ++i) {
          final int b = mEdges[a][i];
          for (int j = 0; j < mDegree; ++j) {
            final int c = mEdges[a][j];
            mStart[a * mDegree + i][j] = (c % mTypes) * radix + index[c][b];
          }
        }
        for (int i = 0; i < radix; ++i) {
          final int b = mSkip[a][i];
          if (b < 0) {
            continue;
          }
          // Replacing an old vertex by b leaves the preceding new vertex
          // a fixed. The old vertex is any common neighbor of a and b.
          final int[] common = new int[mDegree];
          int size = 0;
          for (int j = 0; j < mDegree; ++j) {
            for (final int c : mEdges[b]) {
              if (c == mEdges[a][j]) {
                common[size++] = j;
              }
            }
          }
          mEnd[a][i] = Arrays.copyOf(common, size);
          for (int j = 0; j < mDegree; ++j) {
            final int[] choices = new int[size];
            for (int k = 0; k < size; ++k) {
              choices[k] = common[k] * radix + index[mEdges[a][common[k]]][mEdges[b][j]];
            }
            mMiddle[a][i * mDegree + j] = choices;
          }
        }
      }
      int size = mTypes;
      for (int i = 1; i < height; ++i) {
        size = Math.multiplyExact(size, radix);
      }
      mValues = new Z[size];
      Arrays.fill(mValues, Z.ONE);
      mTotals.add(Z.valueOf(mOrder).pow(height));
    }

    private void transfer(final int[][] choices, final int offset, final int dest, final int len, final Z[] out) {
      for (int i = 0; i < choices.length; ++i) {
        final int[] sources = choices[i];
        if (sources != null) {
          for (int j = 0; j < len; ++j) {
            Z sum = Z.ZERO;
            for (final int k : sources) {
              sum = sum.add(mValues[offset + k * len + j]);
            }
            out[dest + i * len + j] = sum;
          }
        }
      }
    }

    private void prefix(final int a, final int pos, final int depth, final int len, final boolean last, final Z[] out) {
      if (depth == 0) {
        if (last) {
          transfer(mEnd[a], pos * mDegree, pos * mRadix, 1, out);
        } else {
          final int offset = pos * mDegree * len * mRadix;
          transfer(mMiddle[a], offset, offset, len, out);
        }
      } else {
        for (int i = 0; i < mRadix && mSkip[a][i] >= 0; ++i) {
          prefix(mSkip[a][i] % mTypes, pos * mRadix + i, depth - 1, len, last, out);
        }
      }
    }

    private Z count(final int n) {
      while (mTotals.size() < n) {
        // Between two partial columns the single crossing edge has degree
        // choices, while the other steps use the two-step alphabet.
        final int size = mValues.length;
        int len = size / (mTypes * mRadix);
        final Z[] first = new Z[len * mStart.length];
        transfer(mStart, 0, 0, len, first);
        mValues = first;
        for (int i = 1; i < mHeight; ++i) {
          final boolean last = i == mHeight - 1;
          if (!last) {
            len /= mRadix;
          }
          final Z[] out = new Z[last ? size : first.length];
          Arrays.fill(out, Z.ZERO);
          for (int a = 0; a < mTypes; ++a) {
            prefix(a, a, i - 1, len, last, out);
          }
          mValues = out;
        }
        Z sum = Z.ZERO;
        for (final Z value : mValues) {
          sum = sum.add(value);
        }
        mTotals.add(sum.multiply(mOrder / mTypes));
      }
      return mTotals.get(n - 1);
    }
  }

  private Z count(final int h, final int w) {
    if (w == 1) {
      return Z.valueOf(mOrder).pow(h);
    }
    if (h == 1) {
      return Z.valueOf(mDegree).pow(w - 1).multiply(mOrder);
    }
    if (w > 2L * h - 1) {
      while (mColumns.size() <= h) {
        mColumns.add(null);
      }
      if (mColumns.get(h) == null) {
        mColumns.set(h, new Columns(h));
      }
      return mColumns.get(h).count(w);
    }
    while (mRows.size() <= w) {
      mRows.add(null);
    }
    if (mRows.get(w) == null) {
      mRows.set(w, new Strip(w));
    }
    return mRows.get(w).count(h);
  }

  @Override
  public Z next() {
    final int h;
    final int w;
    if (mWidth == -1) {
      if (++mK > mN) {
        ++mN;
        mK = 1;
      }
      h = mK;
      w = mN + 1 - mK;
    } else {
      ++mN;
      h = mWidth < 0 ? -mWidth : mN;
      w = mWidth > 0 ? mWidth : mN;
    }
    final Z total = count(h, w);
    final Z result = mFixed ? total.divide(mOrder) : total;
    return mFaces ? result.shiftLeft((long) h * w - 1) : result;
  }
}
