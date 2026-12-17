package irvine.oeis.games;

import java.util.ArrayList;
import java.util.List;

import irvine.oeis.FiniteSequence;

/**
 * Connected face sets via the vertices, edges and triangles of an icosahedron.
 * @author Gregory Morse
 */
public class IcosahedralFaces extends FiniteSequence {

  /** Face adjacency graph. */
  protected enum Graph { ICOSIDODECAHEDRON, RHOMBIC_TRIACONTAHEDRON, TRIAKIS_ICOSAHEDRON, PENTAKIS_DODECAHEDRON, TRUNCATED_DODECAHEDRON }

  // Encode a cell by a set of icosahedral vertices. For a truncation, distinguish
  // an edge of the triangle by storing its two endpoints in the upper 12 bits.
  private static List<Integer> cells(final Graph graph) {
    final List<Integer> cells = new ArrayList<>();
    if (graph == Graph.ICOSIDODECAHEDRON) {
      for (int i = 0; i < 12; ++i) {
        for (int j = 0; j < i; ++j) {
          if ((PlatonicGraphs.ICOSAHEDRON[i] & (1 << j)) != 0) {
            cells.add((1 << i) | (1 << j));
          }
        }
      }
    } else if (graph == Graph.TRUNCATED_DODECAHEDRON) {
      for (final int face : PlatonicGraphs.triangles()) {
        for (int t = face; t != 0; t &= t - 1) {
          cells.add(face | ((face ^ Integer.lowestOneBit(t)) << 12));
        }
      }
    } else {
      for (int i = 0; i < 12; ++i) {
        cells.add(1 << i);
      }
      cells.addAll(PlatonicGraphs.triangles());
    }
    return cells;
  }

  private static boolean adjacent(final Graph graph, final int a, final int b) {
    if (graph == Graph.TRUNCATED_DODECAHEDRON) {
      return (a & 4095) == (b & 4095) || (a >>> 12) == (b >>> 12);
    }
    if (graph == Graph.ICOSIDODECAHEDRON) {
      final int ends = a ^ b;
      return (a & b) != 0 && (PlatonicGraphs.ICOSAHEDRON[Integer.numberOfTrailingZeros(ends)] & ends) != 0;
    }
    if (Integer.bitCount(a) != Integer.bitCount(b)) {
      return (a & b) != 0;
    }
    if (Integer.bitCount(a) == 1) {
      return graph == Graph.TRIAKIS_ICOSAHEDRON && (PlatonicGraphs.ICOSAHEDRON[Integer.numberOfTrailingZeros(a)] & b) != 0;
    }
    return graph == Graph.PENTAKIS_DODECAHEDRON && Integer.bitCount(a & b) == 2;
  }

  private static int image(final int v, final int[] p) {
    int result = 0;
    for (int t = v; t != 0; t &= t - 1) {
      final int i = Integer.numberOfTrailingZeros(t);
      result |= 1 << (i < 12 ? p[i] : p[i - 12] + 12);
    }
    return result;
  }

  private static long[] count(final Graph graph, final boolean rotations) {
    final List<Integer> cells = cells(graph);
    final long[] adj = new long[cells.size()];
    for (int i = 0; i < adj.length; ++i) {
      for (int j = 0; j < i; ++j) {
        if (adjacent(graph, cells.get(i), cells.get(j))) {
          adj[i] |= 1L << j;
          adj[j] |= 1L << i;
        }
      }
    }
    final List<int[]> sym = new ArrayList<>();
    for (final int[] p : PlatonicGraphs.symmetries(false, rotations)) {
      sym.add(cells.stream().mapToInt(v -> cells.indexOf(image(v, p))).toArray());
    }
    return ConnectedSubsets.orbits(adj, sym);
  }

  /** Construct the sequence, optionally excluding reflections. */
  protected IcosahedralFaces(final Graph graph, final boolean rotations) {
    super(0, FINITE, count(graph, rotations));
  }
}
