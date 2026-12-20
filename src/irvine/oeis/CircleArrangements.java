package irvine.oeis;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import irvine.math.z.Z;
import irvine.util.Permutation;

/**
 * Enumerate simple arrangements of at most four circles, up to reflection.
 * @author Gregory Morse
 */
public final class CircleArrangements {

  private static final class Regions {
    private final int mTotal;
    private final int mCovered;

    private Regions(final int total, final int covered) {
      mTotal = total;
      mCovered = covered;
    }
  }

  private final List<Map<String, Regions>> mSets = new ArrayList<>();
  private final List<Map<String, Regions>> mPieces = new ArrayList<>();

  // A connected crossing diagram on the sphere. The four darts at a
  // crossing are numbered cyclically. Opposite darts continue a circle.
  private static final class Diagram {
    private final int[] mTwin;
    private final int[] mFace;
    private final int[] mInside;
    private final List<List<Integer>> mLoops = new ArrayList<>();

    private Diagram(final int[] twin, final int[] color) {
      mTwin = twin;
      mFace = new int[twin.length];
      Arrays.fill(mFace, -1);
      for (int d = 0; d < twin.length; ++d) {
        if (mFace[d] < 0) {
          final List<Integer> loop = new ArrayList<>();
          int a = d;
          while (mFace[a] < 0) {
            loop.add(a);
            mFace[a] = mLoops.size();
            final int t = twin[a];
            a = (t & ~3) | ((t + 1) & 3);
          }
          mLoops.add(loop);
        }
      }
      mInside = new int[mLoops.size()];
      if (mLoops.size() == twin.length / 4 + 2) {
        // Crossing an arc toggles membership of exactly one disk.
        Arrays.fill(mInside, -1);
        mInside[0] = 0;
        final List<Integer> queue = new ArrayList<>();
        queue.add(0);
        for (int k = 0; k < queue.size(); ++k) {
          final int i = queue.get(k);
          for (final int d : mLoops.get(i)) {
            final int j = mFace[twin[d]];
            if (mInside[j] < 0) {
              mInside[j] = mInside[i] ^ color[d];
              queue.add(j);
            }
          }
        }
      }
    }

    // Traverse the dual map from the exterior face. Minimize over starting
    // darts and both orientations to forget all labels and allow reflection.
    private String code(final int root, final String[] contents) {
      String best = null;
      for (final int start : mLoops.get(root)) {
        for (int step = -1; step <= 1; step += 2) {
          final int[] order = new int[mLoops.size()];
          final int[] label = new int[order.length];
          order[0] = start;
          label[root] = 1;
          final int[] arcs = new int[mTwin.length];
          int edge = 0;
          int size = 1;
          final StringBuilder key = new StringBuilder("[");
          for (int i = 0; i < size; ++i) {
            final int f = mFace[order[i]];
            final List<Integer> loop = mLoops.get(f);
            key.append('(').append(contents[f]).append(')');
            int pos = loop.indexOf(order[i]);
            for (int j = 0; j < loop.size(); ++j) {
              final int t = mTwin[loop.get(pos)];
              final int g = mFace[t];
              if (label[g] == 0) {
                order[size++] = t;
                label[g] = size;
              }
              if (arcs[t] == 0) {
                arcs[t] = ++edge;
                arcs[mTwin[t]] = edge;
              }
              key.append((char) ('A' + label[g])).append((char) ('a' + arcs[t]));
              pos = (pos + step + loop.size()) % loop.size();
            }
          }
          final String s = key.append(']').toString();
          if (best == null || s.compareTo(best) < 0) {
            best = s;
          }
        }
      }
      return best;
    }
  }

  private void fill(final Diagram diagram, final int root, final String[] contents, final int start, final int size, final int total, final int covered) {
    if (size == mPieces.size() - 1) {
      mPieces.get(size).put(diagram.code(root, contents), new Regions(total, covered));
      return;
    }
    for (int j = start; j < contents.length; ++j) {
      if (j != root) {
        for (int k = 1; k + size < mPieces.size(); ++k) {
          for (final Map.Entry<String, Regions> e : mSets.get(k).entrySet()) {
            contents[j] = e.getKey();
            final Regions r = e.getValue();
            fill(diagram, root, contents, j + 1, size + k, total + r.mTotal,
              covered + (diagram.mInside[j] == diagram.mInside[root] ? r.mCovered : r.mTotal));
          }
        }
        contents[j] = "";
      }
    }
  }

  private void embed(final int[][] rows, final int edges) {
    final int[] twin = new int[8 * edges];
    final int[] color = new int[twin.length];
    for (int i = 0; i < rows.length; ++i) {
      final int[] row = rows[i];
      int prev = row[row.length - 1] + 2;
      for (final int d : row) {
        twin[d] = prev;
        twin[prev] = d;
        color[d] = 1 << i;
        color[prev] = 1 << i;
        prev = d + 2;
      }
    }
    final Diagram diagram = new Diagram(twin, color);
    // Euler's formula for this connected four-regular map.
    if (diagram.mLoops.size() == 2 * edges + 2) {
      final String[] contents = new String[diagram.mLoops.size()];
      Arrays.fill(contents, "");
      for (int root = 0; root < contents.length; ++root) {
        int covered = 0;
        for (final int mask : diagram.mInside) {
          if (mask != diagram.mInside[root]) {
            ++covered;
          }
        }
        fill(diagram, root, contents, 0, rows.length, contents.length - 1, covered);
      }
    }
  }

  private void orders(final int i, final int[][] rows, final int[][] crossing, final int edges, final int[] neighbors, final int[][] inside) {
    if (i == rows.length) {
      embed(rows, edges);
      return;
    }
    final int[] row = new int[2 * Integer.bitCount(neighbors[i])];
    int k = 0;
    for (int j = 0; j < rows.length; ++j) {
      if ((neighbors[i] & (1 << j)) != 0) {
        row[k++] = crossing[i][j];
        row[k++] = crossing[j][i] + 1;
      }
    }
    // Fix the first crossing to eliminate cyclic shifts. At crossing (i,j)
    // circle i enters j, and at (j,i) it leaves j.
    final Permutation perm = new Permutation(Arrays.copyOfRange(row, 1, row.length));
    int[] tail;
    while ((tail = perm.next()) != null) {
      System.arraycopy(tail, 0, row, 1, tail.length);
      int mask = 0;
      for (int pass = 0; pass < 2; ++pass) {
        for (final int d : row) {
          inside[i][d / 4] = mask;
          for (int j = 0; j < rows.length; ++j) {
            if (d == crossing[i][j]) {
              mask |= 1 << j;
            } else if (d == crossing[j][i] + 1) {
              mask &= ~(1 << j);
            }
          }
        }
      }
      boolean ok = true;
      for (int j = 0; j < i; ++j) {
        if (crossing[i][j] >= 0) {
          // At both crossings the two circles must agree on membership in every common neighbor.
          final int a = crossing[i][j] / 4;
          final int b = crossing[j][i] / 4;
          final int diff = (inside[i][a] ^ inside[j][a]) | (inside[i][b] ^ inside[j][b]);
          ok &= (diff & neighbors[i] & neighbors[j]) == 0;
        }
      }
      if (ok) {
        rows[i] = row;
        orders(i + 1, rows, crossing, edges, neighbors, inside);
      }
    }
  }

  private void connected(final int n) {
    for (int graph = 1; graph < 1 << (n * (n - 1) / 2); ++graph) {
      final int edges = Integer.bitCount(graph);
      if (edges < n - 1) {
        continue;
      }
      final int[] neighbors = new int[n];
      final int[][] crossing = new int[n][n];
      int bit = 1;
      int d = 0;
      for (int i = 0; i < n; ++i) {
        Arrays.fill(crossing[i], -2);
        for (int j = 0; j < i; ++j) {
          if ((graph & bit) != 0) {
            neighbors[i] |= 1 << j;
            neighbors[j] |= 1 << i;
            crossing[i][j] = d;
            crossing[j][i] = d + 4;
            d += 8;
          }
          bit <<= 1;
        }
      }
      // With at most four vertices and at least n-1 edges, only isolated vertices can disconnect the graph.
      if (Arrays.stream(neighbors).noneMatch(x -> x == 0)) {
        orders(0, new int[n][], crossing, edges, neighbors, new int[n][2 * edges]);
      }
    }
  }

  private void build(final int n) {
    final Map<String, Regions> pieces = new HashMap<>();
    mPieces.add(pieces);
    // A single enclosing circle covers all its contents.
    for (final Map.Entry<String, Regions> e : mSets.get(n - 1).entrySet()) {
      final int total = e.getValue().mTotal + 1;
      pieces.put("{" + e.getKey() + "}", new Regions(total, total));
    }
    for (int k = 2; k <= n; ++k) {
      connected(k);
    }
    // Unordered multisets of exterior components. At these sizes every
    // proper subarrangement (at most three circles) is mirror symmetric.
    final List<Map<String, Regions>> sets = new ArrayList<>();
    sets.add(mSets.get(0));
    for (int k = 1; k <= n; ++k) {
      sets.add(new HashMap<>());
    }
    for (int k = 1; k <= n; ++k) {
      for (final Map.Entry<String, Regions> e : mPieces.get(k).entrySet()) {
        final Regions a = e.getValue();
        for (int size = k; size <= n; ++size) {
          for (final Map.Entry<String, Regions> f : sets.get(size - k).entrySet()) {
            final Regions b = f.getValue();
            sets.get(size).put(f.getKey() + e.getKey(), new Regions(a.mTotal + b.mTotal, a.mCovered + b.mCovered));
          }
        }
      }
    }
    mSets.add(sets.get(n));
  }

  /** Construct the arrangement counter. */
  public CircleArrangements() {
    mSets.add(Map.of("", new Regions(0, 0)));
    mPieces.add(Map.of());
  }

  private Map<String, Regions> arrangements(final int n) {
    // Kang and Muller: every simple arrangement of at most four pseudocircles
    // can be realized by circles. From five on this no longer holds.
    if (n > 4) {
      throw new UnsupportedOperationException();
    }
    while (mSets.size() <= n) {
      build(mSets.size());
    }
    return mSets.get(n);
  }

  /**
   * Sum the numbers of bounded faces.
   * @param n number of circles
   * @param coveredOnly whether to exclude gaps between disks
   * @return total face count
   */
  public Z regions(final int n, final boolean coveredOnly) {
    return Z.valueOf(arrangements(n).values().stream().mapToLong(r -> coveredOnly ? r.mCovered : r.mTotal).sum());
  }

  /**
   * Count arrangements with at least one crossing.
   * @param n number of circles
   * @return number of arrangements
   */
  public Z intersecting(final int n) {
    // A component on k circles with e intersecting pairs adds 2e+1 bounded faces.
    return Z.valueOf(arrangements(n).values().stream().filter(r -> r.mTotal > n).count());
  }
}
