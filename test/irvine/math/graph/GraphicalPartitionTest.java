package irvine.math.graph;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

import irvine.math.graph.GraphicalPartition.Kind;
import junit.framework.TestCase;

/**
 * Exhaustive small realization tests for graphical partitions.
 * @author Gregory Morse
 */
public class GraphicalPartitionTest extends TestCase {

  private Set<String> realizations(final int vertices, final boolean loops, final boolean connected) {
    final int edgeCount = vertices * (vertices - 1) / 2 + (loops ? vertices : 0);
    final Set<String> results = new HashSet<>();
    for (int mask = 0; mask < 1 << edgeCount; ++mask) {
      final int[] degrees = new int[vertices];
      final int[] adjacent = new int[vertices];
      int bit = 0;
      for (int i = 0; i < vertices; ++i) {
        for (int j = loops ? i : i + 1; j < vertices; ++j) {
          if ((mask & (1 << bit++)) != 0) {
            ++degrees[i];
            ++degrees[j];
            adjacent[i] |= 1 << j;
            adjacent[j] |= 1 << i;
          }
        }
      }
      if (connected) {
        int reach = 1;
        for (int k = 0; k < vertices; ++k) {
          for (int i = 0; i < vertices; ++i) {
            if ((reach & (1 << i)) != 0) {
              reach |= adjacent[i];
            }
          }
        }
        if (reach != (1 << vertices) - 1) {
          continue;
        }
      }
      Arrays.sort(degrees);
      results.add(Arrays.toString(degrees));
    }
    return results;
  }

  private void check(final Set<String> realizations, final int[] degrees, final int index,
                     final int min, final int max, final Kind kind) {
    if (index == degrees.length) {
      final String key = Arrays.toString(degrees);
      assertEquals(key, realizations.contains(key), GraphicalPartition.matches(degrees, kind));
    } else {
      for (int d = min; d <= max; ++d) {
        degrees[index] = d;
        check(realizations, degrees, index + 1, d, max, kind);
      }
    }
  }

  public void testSimple() {
    check(realizations(5, false, false), new int[5], 0, 0, 5, Kind.SIMPLE);
    check(realizations(5, false, true), new int[5], 0, 0, 5, Kind.CONNECTED_SIMPLE);
  }

  public void testLoops() {
    check(realizations(4, true, false), new int[4], 0, 0, 6, Kind.LOOPS);
  }
}
