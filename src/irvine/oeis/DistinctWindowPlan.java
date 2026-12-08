package irvine.oeis;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Graph and linear-equation plans for the distinct-window count.
 * The plans depend only on the number of differences, not on the labels.
 *
 * A partition identifies equal prefix levels along the difference path.
 * The edge differences in the resulting quotient graph must sum to zero
 * around each cycle. Bridges give no constraint, and each cycle lies in
 * one biconnected block. Permuting edge pairs or reversing their orientations
 * preserves the label count, so only the multiset of undirected blocks matters.
 */
final class DistinctWindowPlan {

  private static final long[] FACT = new long[9];
  private static final Map<Integer, DistinctWindowPlan> PLANS = new HashMap<>();

  static {
    FACT[0] = 1;
    for (int j = 1; j < FACT.length; ++j) {
      FACT[j] = j * FACT[j - 1];
    }
  }

  static final class Block {
    final int mEdges;
    final int[] mDomains;
    final int[][] mVectors;
    final int[][] mSizes;
    final long mFactor;

    private Block(final int edges, final int[] domains, final int[][] vectors, final int[][] sizes, final long factor) {
      mEdges = edges;
      mDomains = domains;
      mVectors = vectors;
      mSizes = sizes;
      mFactor = factor;
    }
  }

  private static final class Canonical {
    private final int[][] mGraph;
    private final int[] mDegree;
    private final int[] mSortedDegrees;
    private final int[] mOrder;
    private String mSmallest;

    private Canonical(final int[][] graph) {
      mGraph = graph;
      mDegree = new int[graph.length];
      for (int j = 0; j < graph.length; ++j) {
        for (final int e : graph[j]) {
          mDegree[j] += e;
        }
      }
      mSortedDegrees = mDegree.clone();
      Arrays.sort(mSortedDegrees);
      mOrder = new int[graph.length];
    }

    private void search(final int position, final int used) {
      if (position == mOrder.length) {
        final StringBuilder code = new StringBuilder();
        code.append((char) ('0' + mOrder.length));
        for (int j = 1; j < mOrder.length; ++j) {
          for (int i = 0; i < j; ++i) {
            code.append((char) ('0' + mGraph[mOrder[i]][mOrder[j]]));
          }
        }
        final String key = code.toString();
        if (mSmallest == null || key.compareTo(mSmallest) < 0) {
          mSmallest = key;
        }
        return;
      }
      final int degree = mSortedDegrees[mOrder.length - position - 1];
      for (int i = 0; i < mOrder.length; ++i) {
        if (mDegree[i] == degree && (used & (1 << i)) == 0) {
          mOrder[position] = i;
          search(position + 1, used | (1 << i));
        }
      }
    }

    private String key() {
      search(0, 0);
      return mSmallest;
    }
  }

  private static final class Blocks {
    private final int[] mPath;
    private final int[] mSeen;
    private final int[] mStack;
    private final Map<String, String> mCanonical;
    private final List<String> mKeys = new ArrayList<>();
    private int mTime = 0;
    private int mSize = 0;

    private Blocks(final int[] path, final int vertices, final Map<String, String> canonical) {
      mPath = path;
      mSeen = new int[vertices];
      mStack = new int[path.length - 1];
      mCanonical = canonical;
    }

    private void block(final int last) {
      final int[][] raw = new int[mSeen.length][mSeen.length];
      int used = 0;
      int edges = 0;
      int e;
      do {
        e = mStack[--mSize];
        final int u = mPath[e];
        final int v = mPath[e + 1];
        ++raw[u][v];
        ++raw[v][u];
        used |= (1 << u) | (1 << v);
        ++edges;
      } while (e != last);
      if (edges > 1) {
        final int[] vertices = new int[Integer.bitCount(used)];
        for (int k = 0; used != 0; used &= used - 1) {
          vertices[k++] = Integer.numberOfTrailingZeros(used);
        }
        final int[][] graph = new int[vertices.length][vertices.length];
        final StringBuilder key = new StringBuilder();
        key.append((char) ('0' + vertices.length));
        for (int j = 1; j < vertices.length; ++j) {
          for (int i = 0; i < j; ++i) {
            graph[i][j] = raw[vertices[i]][vertices[j]];
            graph[j][i] = graph[i][j];
            key.append((char) ('0' + graph[i][j]));
          }
        }
        mKeys.add(mCanonical.computeIfAbsent(key.toString(), k -> new Canonical(graph).key()));
      }
    }

    private int visit(final int u, final int parent) {
      int low = mSeen[u] = ++mTime;
      for (int e = 0; e < mStack.length; ++e) {
        if (e == parent) {
          continue;
        }
        final int v;
        if (mPath[e] == u) {
          v = mPath[e + 1];
        } else if (mPath[e + 1] == u) {
          v = mPath[e];
        } else {
          continue;
        }
        if (mSeen[v] == 0) {
          mStack[mSize++] = e;
          final int back = visit(v, e);
          if (back >= mSeen[u]) {
            block(e);
          }
          low = Math.min(low, back);
        } else if (mSeen[v] < mSeen[u]) {
          mStack[mSize++] = e;
          low = Math.min(low, mSeen[v]);
        }
      }
      return low;
    }

    private String key() {
      visit(0, -1);
      mKeys.sort(String::compareTo);
      return String.join("|", mKeys);
    }
  }

  private static boolean route(final int[][] tree, final int u, final int v, final int parent, final int[] row) {
    if (u == v) {
      return true;
    }
    for (int k = 0; k < tree.length; ++k) {
      final int e = tree[u][k];
      if (e != 0 && k != parent && route(tree, k, v, u, row)) {
        row[Math.abs(e) - 1] = -Integer.signum(e);
        return true;
      }
    }
    return false;
  }

  private static Block compile(final String graph) {
    final int vertices = graph.charAt(0) - '0';
    int edges = 0;
    for (int i = 1; i < graph.length(); ++i) {
      edges += graph.charAt(i) - '0';
    }
    final int[][] tree = new int[vertices][vertices];
    final List<int[]> equations = new ArrayList<>();
    int e = 0;
    int index = 1;
    for (int j = 1; j < vertices; ++j) {
      for (int i = 0; i < j; ++i) {
        for (int k = graph.charAt(index++) - '0'; k > 0; --k) {
          final int[] row = new int[edges];
          if (route(tree, i, j, -1, row)) {
            row[e] = 1;
            equations.add(row);
          } else {
            tree[i][j] = e + 1;
            tree[j][i] = -e - 1;
          }
          ++e;
        }
      }
    }
    final int rank = equations.size();
    final List<int[]> columns = new ArrayList<>();
    final int[] sizes = new int[edges];
    for (int j = 0; j < edges; ++j) {
      final int[] column = new int[rank];
      int sign = 0;
      for (int r = 0; r < rank; ++r) {
        final int v = equations.get(r)[j];
        if (sign == 0) {
          sign = Integer.signum(v);
        }
        column[r] = sign * v;
      }
      final int k = equalColumn(columns, column);
      if (k == columns.size()) {
        columns.add(column);
      }
      ++sizes[k];
    }
    return eliminate(edges, rank, columns, sizes);
  }

  private static int equalColumn(final List<int[]> columns, final int[] wanted) {
    int i = 0;
    while (i < columns.size() && !Arrays.equals(columns.get(i), wanted)) {
      ++i;
    }
    return i;
  }

  private static Block eliminate(final int edges, final int rank, final List<int[]> columns, final int[] sizes) {
    final int groups = columns.size();
    final int[][] rows = new int[rank][groups];
    final List<Integer> order = new ArrayList<>();
    for (int j = 0; j < groups; ++j) {
      order.add(j);
      for (int r = 0; r < rank; ++r) {
        rows[r][j] = columns.get(j)[r];
      }
    }
    order.sort(Comparator.comparingInt(j -> -sizes[j]));
    final int[] pivot = new int[groups];
    Arrays.fill(pivot, -1);
    int next = 0;
    for (final int column : order) {
      if (next == rank) {
        break;
      }
      int r = next;
      while (r < rank && rows[r][column] == 0) {
        ++r;
      }
      if (r < rank) {
        final int[] row = rows[r];
        rows[r] = rows[next];
        rows[next] = row;
        final int d = row[column];
        // The columns are taken from a signed network matrix, hence
        // every nonzero pivot in this elimination is a unit.
        if (Math.abs(d) != 1) {
          throw new IllegalStateException("Nonunit cycle-equation pivot");
        }
        for (int j = 0; j < groups; ++j) {
          row[j] *= d;
        }
        for (int i = 0; i < rank; ++i) {
          if (i != next) {
            final int q = rows[i][column];
            for (int j = 0; j < groups; ++j) {
              rows[i][j] -= q * row[j];
            }
          }
        }
        pivot[column] = next++;
      }
    }
    if (next != rank) {
      throw new IllegalStateException("Cycle-equation rank mismatch");
    }
    return groupForms(edges, rank, rows, pivot, sizes, order);
  }

  private static Block groupForms(final int edges, final int rank, final int[][] rows, final int[] pivot,
                                  final int[] sizes, final List<Integer> order) {
    final int[] free = new int[pivot.length - rank];
    final int[] domains = new int[free.length];
    int u = 0;
    for (final int j : order) {
      if (pivot[j] < 0) {
        free[u] = j;
        domains[u++] = 2 * sizes[j];
      }
    }
    final List<int[]> vectors = new ArrayList<>();
    final List<List<Integer>> multiplicities = new ArrayList<>();
    long factor = 1;
    for (int j = 0; j < pivot.length; ++j) {
      final int[] v = new int[free.length];
      int sign = 0;
      for (int i = 0; i < free.length; ++i) {
        final int c = pivot[j] < 0 ? (j == free[i] ? 1 : 0) : -rows[pivot[j]][free[i]];
        if (sign == 0) {
          sign = Integer.signum(c);
        }
        v[i] = sign * c;
      }
      final int i = equalColumn(vectors, v);
      if (i == vectors.size()) {
        vectors.add(v);
        multiplicities.add(new ArrayList<>());
      }
      multiplicities.get(i).add(2 * sizes[j]);
      factor *= FACT[sizes[j]] * FACT[sizes[j]];
    }
    final int[][] sizesByForm = new int[vectors.size()][];
    for (int i = 0; i < vectors.size(); ++i) {
      sizesByForm[i] = multiplicities.get(i).stream().mapToInt(Integer::intValue).sorted().toArray();
    }
    return new Block(edges, domains, vectors.toArray(new int[0][]), sizesByForm, factor);
  }

  private static final class Partitions {
    private final int[] mPath;
    private final int[] mCounts;
    private final Map<String, String> mCanonical = new HashMap<>();
    private final Map<String, Integer> mCases = new LinkedHashMap<>();

    private Partitions(final int edges) {
      mPath = new int[edges + 1];
      mCounts = new int[mPath.length];
      mCounts[0] = 1;
    }

    private void visit(final int position, final int max) {
      if (position == mPath.length) {
        // Mobius inversion on the partition lattice.
        int mu = ((mPath.length - max - 1) & 1) == 0 ? 1 : -1;
        for (int i = 0; i <= max; ++i) {
          mu *= (int) FACT[mCounts[i] - 1];
        }
        mCases.merge(new Blocks(mPath, max + 1, mCanonical).key(), mu, Integer::sum);
      } else {
        for (int i = 0; i <= max + 1; ++i) {
          // A loop would equate two distinct labels in a single pair.
          if (i != mPath[position - 1]) {
            ++mCounts[i];
            mPath[position] = i;
            visit(position + 1, Math.max(i, max));
            --mCounts[i];
          }
        }
      }
    }
  }

  final Block[] mBlocks;
  final int[][] mCases;

  private DistinctWindowPlan(final int pairs) {
    final Partitions p = new Partitions(pairs);
    p.visit(1, 0);
    final Map<String, Integer> ids = new HashMap<>();
    final List<Block> blocks = new ArrayList<>();
    mCases = new int[p.mCases.size()][];
    int j = 0;
    for (final Map.Entry<String, Integer> e : p.mCases.entrySet()) {
      final String[] keys = e.getKey().isEmpty() ? new String[0] : e.getKey().split("\\|");
      final int[] c = new int[keys.length + 1];
      c[0] = e.getValue();
      for (int k = 0; k < keys.length; ++k) {
        c[k + 1] = ids.computeIfAbsent(keys[k], key -> {
          blocks.add(compile(key));
          return blocks.size() - 1;
        });
      }
      mCases[j++] = c;
    }
    mBlocks = blocks.toArray(new Block[0]);
  }

  static synchronized DistinctWindowPlan of(final int pairs) {
    return PLANS.computeIfAbsent(pairs, DistinctWindowPlan::new);
  }
}
