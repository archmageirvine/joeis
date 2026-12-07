package irvine.oeis.a400;

import java.util.concurrent.atomic.AtomicBoolean;

import irvine.math.graph.Graph;
import irvine.math.nauty.GenerateGraphs;
import irvine.math.z.Z;
import irvine.oeis.ParallelGenerateGraphsSequence;
import irvine.oeis.Sequence0;
import irvine.util.string.StringUtils;

/**
 * A400041 Maximum number of edges in a simple graph on n vertices in which every cycle has more vertices than chords.
 * @author Sean A. Irvine
 */
public class A400041 extends Sequence0 {

  private final boolean mVerbose = "true".equals(System.getProperty("oeis.verbose"));
  private int mN = -1;
  private int mE = 1;

  /*
   * Enumerate cycles whose least vertex is start.
   */
  private static boolean search(final Graph graph, final int start, final int vertex, final int length, final int[] path, final boolean[] used) {
    // Check whether the current path can be closed into a cycle.
    if (length >= 3 && graph.isAdjacent(vertex, start)) {
      // Only examine one of the two orientations.
      if (path[1] < path[length - 1] && hasTooManyChords(graph, path, length)) {
        return false;
      }
    }

    // Extend the current path. All vertices must be greater than start,
    // ensuring that start is the least vertex of the cycle.
    for (int v = start + 1; v < graph.order(); ++v) {
      if (!used[v] && graph.isAdjacent(vertex, v)) {
        used[v] = true;
        path[length] = v;
        if (!search(graph, start, v, length + 1, path, used)) {
          return false;
        }
        used[v] = false;
      }
    }
    return true;
  }

  /**
   * Test whether a cycle has at least as many chords as vertices.
   * @param graph the graph
   * @param path the cycle vertices in order
   * @param length the cycle length
   * @return true if the cycle violates the condition
   */
  private static boolean hasTooManyChords(final Graph graph, final int[] path, final int length) {
    int chords = 0;
    for (int i = 0; i < length; ++i) {
      for (int j = i + 1; j < length; ++j) {
        // Ignore the edges belonging to the cycle itself.
        if (j == i + 1 || (i == 0 && j == length - 1)) {
          continue;
        }
        if (graph.isAdjacent(path[i], path[j])) {
          if (++chords >= length) {
            return true;
          }
        }
      }
    }
    return false;
  }

  /**
   * Test if every cycle in a graph has more vertices than chords.
   * @param graph the graph
   * @return true iff every cycle has more vertices than chords
   */
  private boolean is(final Graph graph) {
    final int n = graph.order();
    final int[] path = new int[n];
    final boolean[] used = new boolean[n];
    for (int start = 0; start < n; ++start) {
      path[0] = start;
      used[start] = true;
      if (!search(graph, start, start, 1, path, used)) {
        return false;
      }
      used[start] = false;
    }
    return true;
  }

  private boolean is(final int n, final int e) {
    if (mVerbose) {
      StringUtils.message("Starting n=" + n + " e=" + e);
    }
    final AtomicBoolean found = new AtomicBoolean(false);
    return !new ParallelGenerateGraphsSequence(n - 1, 0, GenerateGraphs.K5_FREE, () -> g -> {
      if (found.get()) {
        return 0;
      }
      if (is(g)) {
        found.set(true);
        return 1;
      }
      return 0;
    }) {
      @Override
      protected boolean isCancelled() {
        return found.get();
      }

      @Override
      protected void graphGenInit(final GenerateGraphs gg) {
        gg.setVertices(n);
        gg.setMinEdges(e);
        gg.setMaxEdges(e);
        gg.setConnectionLevel(1);
      }
    }.next().isZero();
  }

  @Override
  public Z next() {
    if (++mN < 2) {
      return Z.ZERO;
    }
    while (true) {
      if (!is(mN, mE)) {
        return Z.valueOf(mE - 1);
      }
      ++mE;
    }
  }
}
