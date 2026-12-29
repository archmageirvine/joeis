package irvine.oeis.a215;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A215577 Number of nonintersecting (or self-avoiding) rook paths joining opposite corner cells of an n X n X n grid, avoiding cells that are not on the surface.
 * @author Sean A. Irvine
 */
public class A215577 extends Sequence1 {

  // After Robert P. P. McKone

  private int mN = 0;

  private static final class State {
    private final int[] mPairs;
    private final int mHash;

    State(final int[] pairs) {
      mPairs = pairs.clone();
      Arrays.sort(mPairs);
      mHash = Arrays.hashCode(mPairs);
    }

    @Override
    public int hashCode() {
      return mHash;
    }

    @Override
    public boolean equals(final Object obj) {
      return obj instanceof State && Arrays.equals(mPairs, ((State) obj).mPairs);
    }
  }

  private void add(final Map<State, Z> map, final int[] pairs, final Z weight) {
    final State state = new State(pairs);
    final Z old = map.get(state);
    map.put(state, old == null ? weight : old.add(weight));
  }

  private int encode(final int a, final int b, final int base) {
    return Math.min(a, b) * base + Math.max(a, b);
  }

  @Override
  public Z next() {
    ++mN;

    // Enumerate boundary vertices in lexicographic order.
    final int[][] vertices = new int[6 * mN * mN][3];
    int m = 0;
    for (int x = 0; x < mN; ++x) {
      for (int y = 0; y < mN; ++y) {
        for (int z = 0; z < mN; ++z) {
          if (x == 0 || x == mN - 1 || y == 0 || y == mN - 1 || z == 0 || z == mN - 1) {
            vertices[m++] = new int[] {x, y, z};
          }
        }
      }
    }

    // The unique vertex when n=1.
    if (m == 1) {
      return Z.ONE;
    }

    final int base = m + 1;
    // Later neighbours of each vertex.
    final int[][] out = new int[m + 1][];
    for (int i = 0; i < m; ++i) {
      int count = 0;
      for (int j = i + 1; j < m; ++j) {
        final int dist = Math.abs(vertices[i][0] - vertices[j][0])
          + Math.abs(vertices[i][1] - vertices[j][1])
          + Math.abs(vertices[i][2] - vertices[j][2]);
        if (dist == 1) {
          ++count;
        }
      }
      out[i + 1] = new int[count];
      int k = 0;
      for (int j = i + 1; j < m; ++j) {
        final int dist = Math.abs(vertices[i][0] - vertices[j][0])
          + Math.abs(vertices[i][1] - vertices[j][1])
          + Math.abs(vertices[i][2] - vertices[j][2]);
        if (dist == 1) {
          out[i + 1][k++] = j + 1;
        }
      }
    }

    // Initial state: virtual vertex 0 connected to vertex 1.
    Map<State, Z> dp = new HashMap<>();
    dp.put(new State(new int[] {encode(0, 1, base)}), Z.ONE);

    // Process vertices 1 through m-1.
    for (int i = 1; i < m; ++i) {
      final Map<State, Z> next = new HashMap<>();
      for (final Map.Entry<State, Z> entry : dp.entrySet()) {
        final int[] pairs = entry.getKey().mPairs;
        final Z weight = entry.getValue();
        final int[] t = new int[2];
        int nt = 0;
        final int[] r = new int[pairs.length];
        int nr = 0;
        // Find endpoints connected to i, and remove those pairs.
        for (final int p : pairs) {
          final int a = p / base;
          final int b = p % base;
          if (a == i || b == i) {
            if (nt < 2) {
              t[nt++] = a == i ? b : a;
            } else {
              nt = 3;
              break;
            }
          } else {
            r[nr++] = p;
          }
        }

        if (nt > 2) {
          continue;
        }

        // Option 1: leave vertex i unused.
        if (nt == 0) {
          add(next, pairs, weight);
        }

        final int[] neighbours = out[i];
        if (nt == 0) {
          // Connect i to two later neighbours.
          for (int a = 0; a < neighbours.length; ++a) {
            for (int b = a + 1; b < neighbours.length; ++b) {
              final int u = neighbours[a];
              final int v = neighbours[b];
              final int[] q = Arrays.copyOf(r, nr + 1);
              q[nr] = encode(u, v, base);
              add(next, q, weight);
            }
          }
        } else if (nt == 1) {
          // Connect the existing path endpoint through i
          // to one later neighbour.
          for (final int v : neighbours) {
            if (v != t[0]) {
              final int[] q = Arrays.copyOf(r, nr + 1);
              q[nr] = encode(t[0], v, base);
              add(next, q, weight);
            }
          }
        } else {
          // Join two existing path components through i.
          if (t[0] != t[1]) {
            final int[] q = Arrays.copyOf(r, nr + 1);
            q[nr] = encode(t[0], t[1], base);
            add(next, q, weight);
          }
        }
      }

      dp = next;
    }

    // One connected path from virtual vertex 0 to vertex m.
    final Z result = dp.get(new State(new int[] {encode(0, m, base)}));
    return result == null ? Z.ZERO : result;
  }
}
