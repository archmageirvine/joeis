package irvine.oeis;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Independent small-board enumeration on the triangular lattice.
 * @author Gregory Morse
 */
public class TriangularNeighborColorCountTest extends TestCase {

  private static long literal(final int[][] neighbors, final int[] values, final int cell, final int[] target) {
    if (cell < values.length) {
      long count = 0;
      for (int color = 0; color <= neighbors[cell].length && color < target.length; ++color) {
        values[cell] = color;
        count += literal(neighbors, values, cell + 1, target);
      }
      return count;
    }
    for (int k = 0; k < values.length; ++k) {
      int count = 0;
      for (final int j : neighbors[k]) {
        if (values[j] == target[values[k]]) {
          ++count;
        }
      }
      if (count != values[k]) {
        return 0;
      }
    }
    return 1;
  }

  private static long literal(final int side, final int[] target) {
    final List<int[]> coordinates = new ArrayList<>();
    for (int a = 0; a < side; ++a) {
      for (int b = 0; a + b < side; ++b) {
        coordinates.add(new int[] {a, b, side - 1 - a - b});
      }
    }
    final int[][] edges = new int[coordinates.size()][];
    for (int v = 0; v < coordinates.size(); ++v) {
      final int[] p = coordinates.get(v);
      final List<Integer> adj = new ArrayList<>();
      for (int u = 0; u < coordinates.size(); ++u) {
        final int[] q = coordinates.get(u);
        if (Math.abs(p[0] - q[0]) + Math.abs(p[1] - q[1]) + Math.abs(p[2] - q[2]) == 2) {
          adj.add(u);
        }
      }
      edges[v] = adj.stream().mapToInt(Integer::intValue).toArray();
    }
    return literal(edges, new int[coordinates.size()], 0, target);
  }

  public void testBruteForce() {
    final int[][] rules = {{4, 3, 2, 0, 1, 0, 2}, {2, 0, 1, 0, 0, 0, 0}, {0, 1, 2, 3, 4, 5, 6},
      {1, 5, 5, 0, 0, 4, 3}, {1, 6, 4, 6, 0, 0, 1}, {3, 5, 0, 1, 3, 6, 1}, {0, 0}, {1, 1}};
    for (final int[] rule : rules) {
      final Sequence seq = new TriangularNeighborColorCountSequence(rule);
      final Sequence two = new TriangularNeighborColorCountSequence(true, rule);
      for (int n = 1; n <= 3; ++n) {
        final Z expected = Z.valueOf(literal(n, rule));
        assertEquals(expected, seq.next());
        assertEquals(expected, two.next());
      }
    }
  }

  public void testSmallRulesExhaustively() {
    for (int code = 0; code < 256; ++code) {
      final int[] rule = {code & 3, (code >>> 2) & 3, (code >>> 4) & 3, code >>> 6};
      final Sequence seq = new TriangularNeighborColorCountSequence(rule);
      final Sequence two = new TriangularNeighborColorCountSequence(true, rule);
      for (int n = 1; n <= 3; ++n) {
        final Z expected = Z.valueOf(literal(n, rule));
        assertEquals(expected, seq.next());
        assertEquals(expected, two.next());
      }
    }
  }

  public void testWideProfile() {
    // With these two colors a zero cannot touch a one, so a connected
    // board must be monochrome. No triangle is regular of degree one.
    final Sequence seq = new TriangularNeighborColorCountSequence(1, 1);
    final Sequence two = new TriangularNeighborColorCountSequence(true, 1, 1);
    for (int n = 1; n <= 17; ++n) {
      assertEquals(Z.ONE, seq.next());
      assertEquals(Z.ONE, two.next());
    }
  }
}
