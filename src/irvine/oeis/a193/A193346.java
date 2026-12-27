package irvine.oeis.a193;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A193346 Number of (directed) Hamiltonian paths on the n X n X n grid graph.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A193346 extends LambdaSequence {

  // One nibble per vertex, recycled after processing it. Zero means unused,
  // 15 means degree two. Degree-one vertices point at their partner, or
  // themselves if the other end has already been made a final endpoint.
  private static final int WIDTH = 14;
  private static final int FULL = 15;
  private static final long END = 1L << (4 * WIDTH);

  private static int slot(final int v) {
    return v % WIDTH + 1;
  }

  private static int get(final long state, final int v) {
    return (int) (state >>> (4 * (v - 1))) & FULL;
  }

  private static long put(final long state, final int v, final int value) {
    return state ^ ((long) (get(state, v) ^ value) << (4 * (v - 1)));
  }

  private static int farEnd(final int v, final int mate) {
    return mate == 0 ? v : mate == v ? 0 : mate;
  }

  private static void join(final Counts next, long state, final int x, final int y, final long complete, final long count) {
    if (x == 0 && y == 0 && state != complete) {
      return; // Closing the path would leave other vertices disconnected.
    }
    if (x != 0) {
      state = put(state, x, y == 0 ? x : y);
    }
    if (y != 0) {
      state = put(state, y, x == 0 ? y : x);
    }
    next.add(state, count);
  }

  private static void extend(final Counts next, final long state, final int v, final int[] adj, final long endpoint, final int weight, final long complete, final long count) {
    final int mate = get(state, v);
    final long rest = put(state, v, 0);
    if (mate == FULL) {
      next.add(rest, count);
      return;
    }
    final int left = mate == v ? 0 : mate;
    if (mate != 0 && endpoint != 0) {
      join(next, rest + endpoint, left, 0, complete, Math.multiplyExact(count, weight));
    }
    for (int i = 0; i < adj.length; ++i) {
      final int u = slot(adj[i]);
      final int a = get(rest, u);
      if (a == FULL || u == left) {
        continue; // Already full or a cycle.
      }
      final int x = farEnd(u, a);
      final long s = a == 0 ? rest : put(rest, u, FULL);
      if (mate != 0) {
        join(next, s, left, x, complete, count);
      } else {
        if (endpoint != 0) {
          join(next, s + endpoint, 0, x, complete, Math.multiplyExact(count, weight));
        }
        for (int j = 0; j < i; ++j) {
          final int w = slot(adj[j]);
          final int b = get(rest, w);
          if (b != FULL && w != x) {
            join(next, b == 0 ? s : put(s, w, FULL), x, farEnd(w, b), complete, count);
          }
        }
      }
    }
  }

  // Split a wide independent layer by the degrees of its last three
  // vertices. They cannot receive edges from within the layer, so the
  // parts stay disjoint until those vertices are reached.
  private static int partition(final long key, final int limit) {
    int part = 0;
    for (int i = limit - 3; i < limit; ++i) {
      final int a = get(key, slot(i));
      part = 3 * part + (a == 0 ? 0 : a == FULL ? 2 : 1);
    }
    return part;
  }

  private static final class Counts {
    private final long[] mKeys;
    private final long[] mValues;
    private final int mMask;
    private int mUsed;

    private Counts(final int bits) {
      mMask = (1 << bits) - 1;
      mKeys = new long[mMask + 1];
      mValues = new long[mMask + 1];
    }

    private void clear() {
      Arrays.fill(mValues, 0);
      mUsed = 0;
    }

    private int find(final long k) {
      long h = (k ^ (k >>> 30)) * 0xbf58476d1ce4e5b9L;
      h = (h ^ (h >>> 27)) * 0x94d049bb133111ebL;
      int i = (int) (h ^ (h >>> 32)) & mMask;
      while (mValues[i] != 0 && mKeys[i] != k) {
        i = (i + 1) & mMask;
      }
      return i;
    }

    private void add(final long k, final long value) {
      final int i = find(k);
      if (mValues[i] == 0) {
        ++mUsed;
        mKeys[i] = k;
      }
      mValues[i] = Math.addExact(mValues[i], value);
    }
  }

  private static long count(final int n) {
    // Number vertices by increasing x+y+z to minimize the sweep bandwidth.
    final int[][][] index = new int[n][n][n];
    final int[] levels = new int[n * n * n];
    int v = 0;
    for (int d = 0; d <= 3 * (n - 1); ++d) {
      for (int x = 0; x < n; ++x) {
        for (int y = 0; y < n; ++y) {
          final int z = d - x - y;
          if (z >= 0 && z < n) {
            levels[v] = d;
            index[x][y][z] = v++;
          }
        }
      }
    }
    final int[][] edges = new int[v][];
    for (int x = 0; x < n; ++x) {
      for (int y = 0; y < n; ++y) {
        for (int z = 0; z < n; ++z) {
          final int[] neighbors = new int[3];
          int j = 0;
          if (x + 1 < n) {
            neighbors[j++] = index[x + 1][y][z];
          }
          if (y + 1 < n) {
            neighbors[j++] = index[x][y + 1][z];
          }
          if (z + 1 < n) {
            neighbors[j++] = index[x][y][z + 1];
          }
          edges[index[x][y][z]] = Arrays.copyOf(neighbors, j);
        }
      }
    }

    // For an even cube each orbit of possible starts under reflections
    // and coordinate permutations contains an even-colored representative.
    // Choose it late in the sweep to delay introducing the first endpoint.
    final int[] starts = new int[v];
    if ((n & 1) == 0) {
      for (int i = n / 2; i < n; ++i) {
        for (int j = n / 2; j <= i; ++j) {
          for (int k = n / 2; k <= j; ++k) {
            final int permutations = i == k ? 1 : i == j || j == k ? 3 : 6;
            starts[index[i][j][((i + j + k) & 1) == 0 ? k : n - 1 - k]] = 8 * permutations;
          }
        }
      }
    }
    final int[] last = new int[v];
    for (int i = 0; i < v; ++i) {
      for (final int j : edges[i]) {
        last[j] = i;
      }
    }
    final int bits = n == 4 ? 22 : 17;
    Counts states = new Counts(bits);
    Counts result = new Counts(bits);
    final Counts a = new Counts(bits);
    final Counts b = new Counts(bits);
    states.add(0, 1);
    int first = 0;
    while (first < v) {
      int limit = first + 1;
      while (limit < v && levels[limit] == levels[first]) {
        ++limit;
      }
      result.clear();
      final int parts = limit - first >= 10 ? 27 : 1;
      for (int part = 0; part < parts; ++part) {
        int split = 1;
        int sub = 0;
        while (sub < split) {
          Counts curr = states;
          for (int k = first; k < limit; ++k) {
            final Counts next = k + 1 == limit ? result : curr == a ? b : a;
            if (next != result) {
              next.clear();
            }
            final long complete = completion(k, v);
            final boolean goal = ((levels[k] + n) & 1) != 0;
            final int weight = Math.max(1, starts[k]);
            for (int i = 0; i <= curr.mMask; ++i) {
              if (curr.mValues[i] != 0) {
                final long key = curr.mKeys[i];
                if (k == first && parts != 1 && partition(key, limit) != part) {
                  continue;
                }
                if (split != 1 && skip(key, k, limit, last, sub, split)) {
                  continue;
                }
                final long flag = endpoint(key, n, goal, starts[k]);
                extend(next, key, slot(k), edges[k], flag, weight, complete, curr.mValues[i]);
                if (next.mUsed > next.mMask * 0.75) {
                  break;
                }
              }
            }
            if (next.mUsed > next.mMask * 0.75) {
              if (next == result || split >= 81) {
                throw new UnsupportedOperationException("Frontier too large");
              }
              // Subdivide by the next output degree, revisiting only
              // unfinished parts. Nothing has yet reached the result.
              sub *= 3;
              split *= 3;
              break;
            }
            curr = next;
          }
          if (curr == result) {
            ++sub;
          }
        }
      }
      final Counts swap = states;
      states = result;
      result = swap;
      first = limit;
    }
    final long total = states.mValues[states.find(3 * END)];
    return (n & 1) == 0 ? total : 2 * total;
  }

  private static long completion(final int k, final int v) {
    if (v - k > WIDTH + 1) {
      return -1;
    }
    long complete = 3 * END;
    for (int j = k + 1; j < v; ++j) {
      complete = put(complete, slot(j), FULL);
    }
    return complete;
  }

  private static boolean skip(final long key, final int k, final int limit, final int[] last, final int part, final int parts) {
    // At this vertex, check degrees just finalized in the following layer.
    int place = parts / 3;
    for (int j = limit; place > 0; ++j, place /= 3) {
      if (last[j] == k - 1) {
        final int mate = get(key, slot(j));
        if ((mate == 0 ? 0 : mate == FULL ? 2 : 1) != part / place % 3) {
          return true;
        }
      }
    }
    return false;
  }

  private static long endpoint(final long key, final int n, final boolean goal, final int start) {
    if ((n & 1) != 0 && goal) {
      // Both endpoints are even on an odd cube. Count undirected paths
      // by choosing the endpoints in sweep order, then double the result.
      return key < END ? END : key < 3 * END ? 2 * END : 0;
    }
    if (start != 0 && (key & END) == 0) {
      return END;
    }
    return goal && (key & (2 * END)) == 0 ? 2 * END : 0;
  }

  /** Construct the sequence. */
  public A193346() {
    // The full diagonal sweep at n = 4 takes several minutes.
    super(1, n -> n == 4 ? Z.valueOf(55493434415544000L) : compute(n));
  }

  /**
   * Count all directed paths without using the cached term.
   * @param n side length
   * @return directed Hamiltonian path count
   */
  public static Z compute(final long n) {
    if (n < 1 || n > 4) {
      throw new UnsupportedOperationException("no further terms known");
    }
    return n == 1 ? Z.ONE : Z.valueOf(count((int) n));
  }
}
