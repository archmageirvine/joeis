package irvine.oeis.games;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import irvine.oeis.FiniteSequence;

/**
 * Connected sets of faces up to a polyhedral symmetry group.
 * @author Gregory Morse
 */
public class PolyhedralFaces extends FiniteSequence {

  /** Symmetries to identify. */
  protected enum Group { FULL, ROTATIONS, TETRAHEDRAL, TETRAHEDRAL_ROTATIONS }

  /** Vertices of the face adjacency graph, given by signed coordinate permutations. */
  protected enum Graph {
    DODECAHEDRON(),
    ICOSAHEDRON(),
    TRUNCATED_CUBE(1, 2, 2),
    TRUNCATED_OCTAHEDRON(0, 1, 2),
    RHOMBICUBOCTAHEDRON(1, 1, 2),
    SNUB_CUBE(1, 2, 3),
    PENTAGONAL_ICOSITETRAHEDRON(1, 2, 3),
    TRUNCATED_CUBOCTAHEDRON(1, 3, 5),
    TRUNCATED_TETRAHEDRON(1, 1, 3),
    TRIAKIS_OCTAHEDRON(),
    TETRAKIS_HEXAHEDRON(),
    DELTOIDAL_ICOSITETRAHEDRON(),
    DISDYAKIS_DODECAHEDRON();

    private final int[] mSeed;

    Graph(final int... seed) {
      mSeed = seed;
    }

    private boolean adjacent(final int[] a, final int[] b) {
      int distance = 0;
      int dot = 0;
      for (int i = 0; i < 3; ++i) {
        final int d = a[i] - b[i];
        distance += d * d;
        dot += a[i] * b[i];
      }
      switch (this) {
        case TRUNCATED_CUBE:
        case RHOMBICUBOCTAHEDRON:
          return distance <= 4;
        case TRUNCATED_CUBOCTAHEDRON:
          return distance <= 8;
        case PENTAGONAL_ICOSITETRAHEDRON:
        case SNUB_CUBE:
          return distance <= 10;
        case TRUNCATED_OCTAHEDRON:
          return distance == 2;
        case TRUNCATED_TETRAHEDRON:
          return distance == 8;
        default:
          // Nonzero coordinates specify a cube face (1), edge (2), or vertex (3).
          final int x = weight(a);
          final int y = weight(b);
          if (x != y) {
            return dot == Math.min(x, y) && (this != DELTOIDAL_ICOSITETRAHEDRON || Math.abs(x - y) == 1);
          }
          return (this == TRIAKIS_OCTAHEDRON && x == 1 && dot == 0)
            || (this == TETRAKIS_HEXAHEDRON && x == 3 && dot == 1);
      }
    }
  }

  private static int weight(final int[] v) {
    return Math.abs(v[0]) + Math.abs(v[1]) + Math.abs(v[2]);
  }

  private static List<int[]> symmetries(final Group group) {
    final List<int[]> result = new ArrayList<>();
    for (int i = 0; i < 3; ++i) {
      for (int step = 1; step <= 2; ++step) {
        for (int mask = 0; mask < 8; ++mask) {
          final boolean even = (Integer.bitCount(mask) & 1) == 0;
          if (!even && (group == Group.TETRAHEDRAL || group == Group.TETRAHEDRAL_ROTATIONS)) {
            continue;
          }
          if (even != (step == 1) && (group == Group.ROTATIONS || group == Group.TETRAHEDRAL_ROTATIONS)) {
            continue;
          }
          final int[] perm = new int[3];
          for (int j = 0; j < 3; ++j) {
            perm[j] = (1 + (i + step * j) % 3) * ((mask & (1 << j)) == 0 ? 1 : -1);
          }
          result.add(perm);
        }
      }
    }
    return result;
  }

  private static int[] image(final int[] v, final int[] perm) {
    final int[] r = new int[3];
    for (int i = 0; i < 3; ++i) {
      r[i] = Integer.signum(perm[i]) * v[Math.abs(perm[i]) - 1];
    }
    return r;
  }

  private static int index(final List<int[]> points, final int[] v) {
    for (int i = 0; i < points.size(); ++i) {
      if (Arrays.equals(points.get(i), v)) {
        return i;
      }
    }
    return -1;
  }

  private static List<int[]> vertices(final Graph graph) {
    final List<int[]> points = new ArrayList<>();
    if (graph.mSeed.length != 0) {
      // Integer coordinates preserve the edge graph; the metric need not be regular.
      final Group group = graph == Graph.SNUB_CUBE || graph == Graph.PENTAGONAL_ICOSITETRAHEDRON ? Group.ROTATIONS
        : graph == Graph.TRUNCATED_TETRAHEDRON ? Group.TETRAHEDRAL : Group.FULL;
      for (final int[] perm : symmetries(group)) {
        final int[] v = image(graph.mSeed, perm);
        if (index(points, v) < 0) {
          points.add(v);
        }
      }
    } else {
      for (int i = 1; i < 27; ++i) {
        final int[] v = {i % 3, i / 3 % 3, i / 9};
        for (int j = 0; j < 3; ++j) {
          if (v[j] == 2) {
            v[j] = -1;
          }
        }
        if (weight(v) != 2 || graph == Graph.DELTOIDAL_ICOSITETRAHEDRON || graph == Graph.DISDYAKIS_DODECAHEDRON) {
          points.add(v);
        }
      }
    }
    return points;
  }

  // In the snub cube each triangle is a 3-clique. The six squares lie
  // on the supporting coordinate planes of the signed (1,2,3) model.
  private static long[] snubFaces(final List<int[]> points, final long[] adj, final List<int[]> sym) {
    final List<Long> faces = new ArrayList<>();
    for (int i = 0; i < adj.length; ++i) {
      for (int j = 0; j < i; ++j) {
        if ((adj[i] & (1L << j)) != 0) {
          final long common = adj[i] & adj[j] & ((1L << j) - 1);
          for (long t = common; t != 0; t &= t - 1) {
            faces.add((1L << i) | (1L << j) | Long.lowestOneBit(t));
          }
        }
      }
    }
    for (int i = 0; i < 3; ++i) {
      for (int sign = -1; sign <= 1; sign += 2) {
        long square = 0;
        for (int j = 0; j < points.size(); ++j) {
          if (points.get(j)[i] == 3 * sign) {
            square |= 1L << j;
          }
        }
        faces.add(square);
      }
    }
    final long[] dual = new long[faces.size()];
    for (int i = 0; i < dual.length; ++i) {
      for (int j = 0; j < i; ++j) {
        if (Long.bitCount(faces.get(i) & faces.get(j)) == 2) {
          dual[i] |= 1L << j;
          dual[j] |= 1L << i;
        }
      }
    }
    final List<int[]> rotations = new ArrayList<>();
    for (final int[] p : sym) {
      final int[] q = new int[dual.length];
      for (int i = 0; i < dual.length; ++i) {
        long set = 0;
        for (long t = faces.get(i); t != 0; t &= t - 1) {
          set |= 1L << p[Long.numberOfTrailingZeros(t)];
        }
        q[i] = faces.indexOf(set);
      }
      rotations.add(q);
    }
    return ConnectedSubsets.orbits(dual, rotations);
  }

  private static long[] count(final Graph graph, final Group group) {
    if (graph == Graph.ICOSAHEDRON || graph == Graph.DODECAHEDRON) {
      final boolean dual = graph == Graph.DODECAHEDRON;
      final long[] counts = ConnectedSubsets.orbits(Arrays.stream(dual ? PlatonicGraphs.DODECAHEDRON : PlatonicGraphs.ICOSAHEDRON).asLongStream().toArray(), PlatonicGraphs.symmetries(dual, group == Group.ROTATIONS));
      return Arrays.copyOfRange(counts, 1, counts.length);
    }
    final List<int[]> points = vertices(graph);
    final int n = points.size();
    final long[] adj = new long[n];
    for (int i = 0; i < n; ++i) {
      for (int j = 0; j < i; ++j) {
        if (graph.adjacent(points.get(i), points.get(j))) {
          adj[i] |= 1L << j;
          adj[j] |= 1L << i;
        }
      }
    }
    final List<int[]> sym = new ArrayList<>();
    for (final int[] perm : symmetries(group)) {
      final int[] p = new int[n];
      for (int i = 0; i < n; ++i) {
        p[i] = index(points, image(points.get(i), perm));
      }
      sym.add(p);
    }
    return graph == Graph.PENTAGONAL_ICOSITETRAHEDRON ? snubFaces(points, adj, sym) : ConnectedSubsets.orbits(adj, sym);
  }

  /**
   * Construct the sequence.
   * @param graph face adjacency graph
   * @param group symmetry group
   */
  protected PolyhedralFaces(final Graph graph, final Group group) {
    super(graph == Graph.ICOSAHEDRON || graph == Graph.DODECAHEDRON ? 1 : 0, FINITE, count(graph, group));
  }
}
