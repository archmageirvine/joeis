package irvine.oeis;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import irvine.math.graph.Graph;
import irvine.math.graph.GraphFactory;
import irvine.math.z.Z;

/**
 * Homomorphisms from rectangular grids to a fixed undirected graph.
 * @author Gregory Morse
 */
public class GridHomomorphisms extends Sequence1 {

  private final int[][] mNeighbors;
  private final int mWidth;
  private final List<Strip> mStrips = new ArrayList<>();
  private int mN;
  private int mK;

  /**
   * Construct the sequence.
   * @param graph target graph
   * @param width strip width, 0 for squares or -1 for the array by antidiagonals
   */
  protected GridHomomorphisms(final Graph graph, final int width) {
    mNeighbors = new int[graph.order()][];
    for (int i = 0; i < graph.order(); ++i) {
      final int[] neighbors = new int[graph.order()];
      int n = 0;
      for (int j = graph.nextVertex(i, -1); j >= 0; j = graph.nextVertex(i, j)) {
        neighbors[n++] = j;
      }
      mNeighbors[i] = Arrays.copyOf(neighbors, n);
    }
    mWidth = width;
  }

  /** Triangular grid with or without edges within a level. */
  protected static Graph triangle(final int side, final boolean horizontal) {
    final Graph g = GraphFactory.create(side * (side + 1) / 2);
    int v = 0;
    for (int r = 1; r <= side; ++r) {
      for (int j = 0; j < r; ++j, ++v) {
        if (r < side) {
          g.addEdge(v, v + r);
          g.addEdge(v, v + r + 1);
        }
        if (horizontal && j > 0) {
          g.addEdge(v - 1, v);
        }
      }
    }
    return g;
  }

  /** Triangles sharing a common vertex. */
  protected static Graph windmill(final int blades) {
    final Graph g = GraphFactory.create(2 * blades + 1);
    for (int j = 1; j <= blades; ++j) {
      g.addEdge(0, 2 * j - 1);
      g.addEdge(0, 2 * j);
      g.addEdge(2 * j - 1, 2 * j);
    }
    return g;
  }

  /** Complete binary tree with the specified number of levels. */
  protected static Graph binaryTree(final int levels) {
    final Graph g = GraphFactory.create((1 << levels) - 1);
    for (int j = 1; j < g.order(); ++j) {
      g.addEdge((j - 1) / 2, j);
    }
    return g;
  }

  // A row is a walk. During a sweep the frontier is also a walk, with one
  // extra vertical edge joining the new row prefix to the old row suffix.
  private final class Strip {
    private final int mW;
    private final int[][] mEnds;
    private final int[][] mLengths;
    private final List<Z> mTotals = new ArrayList<>();
    private Z[] mCounts;

    private Strip(final int width) {
      mW = width;
      mEnds = new int[width][];
      mLengths = new int[width][mNeighbors.length];
      Arrays.fill(mLengths[0], 1);
      mEnds[0] = new int[mNeighbors.length];
      for (int i = 0; i < mNeighbors.length; ++i) {
        mEnds[0][i] = i;
      }
      for (int j = 1; j < width; ++j) {
        // Count walks of j edges starting at each vertex, and list the
        // final vertices of all these walks in lexicographic order.
        int size = 0;
        for (int i = 0; i < mNeighbors.length; ++i) {
          for (final int v : mNeighbors[i]) {
            mLengths[j][i] = Math.addExact(mLengths[j][i], mLengths[j - 1][v]);
          }
          size = Math.addExact(size, mLengths[j][i]);
        }
        mEnds[j] = new int[size];
        int pos = 0;
        for (final int v : mEnds[j - 1]) {
          System.arraycopy(mNeighbors[v], 0, mEnds[j], pos, mNeighbors[v].length);
          pos += mNeighbors[v].length;
        }
      }
      mCounts = new Z[mEnds[width - 1].length];
      Arrays.fill(mCounts, Z.ONE);
      mTotals.add(Z.valueOf(mCounts.length));
    }

    private Z[] extend() {
      final int[] start = new int[mNeighbors.length];
      int size = 0;
      int pos = 0;
      for (int v = 0; v < start.length; ++v) {
        start[v] = pos;
        pos += mLengths[mW - 1][v];
        size = Math.addExact(size, Math.multiplyExact(mNeighbors[v].length, mLengths[mW - 1][v]));
      }
      final Z[] counts = new Z[size];
      pos = 0;
      for (final int[] neighbors : mNeighbors) {
        for (final int v : neighbors) {
          final int len = mLengths[mW - 1][v];
          System.arraycopy(mCounts, start[v], counts, pos, len);
          pos += len;
        }
      }
      return counts;
    }

    // Holding the two adjacent frontier vertices fixed, the old and new
    // corners independently range over their common neighbors. Equal suffixes
    // occur at identical offsets in the corresponding lexicographic blocks.
    private void sweep(final Z[] counts, final int pivot) {
      final int[] lengths = mLengths[mW - pivot - 1];
      final int[][][] offsets = new int[mNeighbors.length][mNeighbors.length][];
      final int[] spans = new int[mNeighbors.length];
      for (int a = 0; a < mNeighbors.length; ++a) {
        final int[] used = new int[mNeighbors.length];
        for (final int v : mNeighbors[a]) {
          for (final int b : mNeighbors[v]) {
            if (used[b] == 0) {
              offsets[a][b] = new int[mNeighbors[a].length];
            }
            offsets[a][b][used[b]++] = spans[a];
            spans[a] += lengths[b];
          }
        }
        for (int b = 0; b < used.length; ++b) {
          offsets[a][b] = used[b] < 2 ? null : Arrays.copyOf(offsets[a][b], used[b]);
        }
      }
      int pos = 0;
      for (final int a : mEnds[pivot - 1]) {
        for (int b = 0; b < lengths.length; ++b) {
          final int[] starts = offsets[a][b];
          if (starts != null) {
            for (int j = pos; j < pos + lengths[b]; ++j) {
              Z sum = counts[j + starts[0]];
              for (int k = 1; k < starts.length; ++k) {
                sum = sum.add(counts[j + starts[k]]);
              }
              for (final int s : starts) {
                counts[j + s] = sum;
              }
            }
          }
        }
        pos += spans[a];
      }
    }

    private Z count(final int height) {
      while (mTotals.size() < height) {
        final Z[] counts = extend();
        for (int j = 1; j < mW; ++j) {
          sweep(counts, j);
        }
        // The transfer is symmetric. Inner products of consecutive vectors
        // and of a vector with itself give the next even and odd heights.
        Z even = Z.ZERO;
        Z odd = Z.ZERO;
        int pos = 0;
        for (int i = 0; i < mCounts.length; ++i) {
          Z sum = Z.ZERO;
          for (int j = 0; j < mNeighbors[mEnds[mW - 1][i]].length; ++j) {
            sum = sum.add(counts[pos++]);
          }
          even = even.add(mCounts[i].multiply(sum));
          odd = odd.add(sum.square());
          mCounts[i] = sum;
        }
        mTotals.add(even);
        mTotals.add(odd);
      }
      return mTotals.get(height - 1);
    }
  }

  @Override
  public Z next() {
    if (mWidth == 0) {
      return new Strip(++mN).count(mN);
    }
    if (mWidth > 0) {
      if (mStrips.isEmpty()) {
        mStrips.add(new Strip(mWidth));
      }
      return mStrips.get(0).count(++mN);
    }
    if (++mK > mN) {
      ++mN;
      mK = 1;
    }
    final int width = Math.min(mK, mN + 1 - mK);
    if (mStrips.size() < width) {
      mStrips.add(new Strip(width));
    }
    return mStrips.get(width - 1).count(mN + 1 - width);
  }
}
