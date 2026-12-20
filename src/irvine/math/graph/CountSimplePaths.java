package irvine.math.graph;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;

/**
 * Count undirected simple paths or cycles by processing vertices in order.
 * @author Gregory Morse
 */
public final class CountSimplePaths {

  private static final int FULL = -1;
  private static final int END = -2;

  // A positive entry is one plus the other endpoint of a partial path.
  // END means that endpoint has already been forgotten. A vertex of
  // degree two is FULL and an unused (or forgotten) vertex is zero.
  private static final class State {
    private final int[] mMate;

    private State(final int[] mate) {
      mMate = mate;
    }

    @Override
    public boolean equals(final Object obj) {
      return obj instanceof State && Arrays.equals(mMate, ((State) obj).mMate);
    }

    @Override
    public int hashCode() {
      return Arrays.hashCode(mMate);
    }
  }

  private final Graph mGraph;
  private final boolean mCycles;
  private final boolean mSpanning;
  private Z mCount = Z.ZERO;

  /**
   * Construct the counter.
   * @param graph undirected simple graph
   * @param cycles count cycles instead of nonempty paths
   * @param spanning require every vertex to be used
   */
  public CountSimplePaths(final Graph graph, final boolean cycles, final boolean spanning) {
    mGraph = graph;
    mCycles = cycles;
    mSpanning = spanning;
  }

  // Join two free ends through the current vertex. One can be END
  // when the current vertex is itself a final endpoint.
  private void join(final Map<State, Z> next, final int[] mate, final int v, final int a, final int b, final Z ways) {
    final int[] t = mate.clone();
    final int x = a == END ? END : t[a] == 0 ? a + 1 : t[a];
    final int y = b == END ? END : t[b] == 0 ? b + 1 : t[b];
    if (a != END) {
      t[a] = FULL;
    }
    if (b != END) {
      t[b] = FULL;
    }
    t[v] = 0;
    final boolean cycle = x > 0 && x == b + 1;
    if (cycle || (x == END && y == END)) {
      if (cycle == mCycles) {
        for (int k = v + 1; k < t.length; ++k) {
          if (t[k] != FULL && (mSpanning || t[k] != 0)) {
            return;
          }
        }
        mCount = mCount.add(ways);
      }
      return;
    }
    if (x > 0) {
      t[x - 1] = y;
    }
    if (y > 0) {
      t[y - 1] = x;
    }
    if (x == END || y == END) {
      int ends = 0;
      for (int k = v + 1; k < t.length; ++k) {
        if (t[k] == END && ++ends > 2) {
          return;
        }
      }
    }
    next.merge(new State(t), ways, Z::add);
  }

  /**
   * Count each edge set once, without an orientation or a starting vertex.
   * @return number of paths or cycles
   */
  public Z count() {
    return count(false);
  }

  /**
   * Count paths with vertex zero as an endpoint.
   * @return number of paths
   */
  public Z countFromZero() {
    if (mCycles) {
      throw new IllegalStateException();
    }
    return count(true);
  }

  private Z count(final boolean fromZero) {
    mCount = Z.ZERO;
    Map<State, Z> states = new HashMap<>();
    states.put(new State(new int[mGraph.order()]), Z.ONE);
    for (int v = 0; v < mGraph.order(); ++v) {
      final boolean fixed = fromZero && v == 0;
      final Map<State, Z> next = new HashMap<>();
      for (final Map.Entry<State, Z> e : states.entrySet()) {
        final int[] mate = e.getKey().mMate;
        final Z ways = e.getValue();
        if (mate[v] == FULL || (mate[v] == 0 && !mSpanning && !fixed)) {
          final int[] t = mate.clone();
          t[v] = 0;
          next.merge(new State(t), ways, Z::add);
        }
        if (mate[v] == FULL) {
          continue;
        }
        if (!mCycles && mate[v] != 0) {
          join(next, mate, v, v, END, ways);
        }
        for (int a = mGraph.nextVertex(v, v); a >= 0; a = mGraph.nextVertex(v, a)) {
          if (mate[a] == FULL) {
            continue;
          }
          if (mate[v] != 0) {
            join(next, mate, v, v, a, ways);
          } else {
            if (!mCycles) {
              join(next, mate, v, END, a, ways);
            }
            if (fixed) {
              continue;
            }
            for (int b = mGraph.nextVertex(v, a); b >= 0; b = mGraph.nextVertex(v, b)) {
              if (mate[b] != FULL) {
                join(next, mate, v, a, b, ways);
              }
            }
          }
        }
      }
      states = next;
    }
    return mCount;
  }
}
