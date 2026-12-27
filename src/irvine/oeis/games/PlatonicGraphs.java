package irvine.oeis.games;

import java.util.ArrayList;
import java.util.List;

import irvine.math.graph.Graph;
import irvine.math.graph.GraphFactory;

/**
 * Vertex adjacency masks of the Platonic graphs.
 * @author Gregory Morse
 */
public final class PlatonicGraphs {

  private PlatonicGraphs() { }

  static final int[] TETRAHEDRON = regular(4);
  static final int[] CUBE = regular(8);
  static final int[] OCTAHEDRON = regular(6);
  static final int[] ICOSAHEDRON = regular(12);
  static final int[] DODECAHEDRON = dual();

  /**
   * Construct the five Platonic graphs in order of increasing face count.
   * @return fresh copies of the graphs
   */
  public static List<Graph> graphs() {
    final List<Graph> graphs = new ArrayList<>();
    for (final int[] adj : new int[][] {TETRAHEDRON, CUBE, OCTAHEDRON, DODECAHEDRON, ICOSAHEDRON}) {
      final Graph graph = GraphFactory.create(adj.length);
      for (int i = 1; i < adj.length; ++i) {
        for (int j = 0; j < i; ++j) {
          if ((adj[i] & (1 << j)) != 0) {
            graph.addEdge(i, j);
          }
        }
      }
      graphs.add(graph);
    }
    return graphs;
  }

  private static void edge(final int[] adj, final int i, final int j) {
    adj[i] |= 1 << j;
    adj[j] |= 1 << i;
  }

  private static int[] regular(final int n) {
    final int[] adj = new int[n];
    if (n == 12) {
      // Two pentagonal caps joined by a belt of triangles.
      for (int k = 0; k < 5; ++k) {
        final int next = (k + 1) % 5;
        edge(adj, 10, k);
        edge(adj, 11, k + 5);
        edge(adj, k, next);
        edge(adj, k + 5, next + 5);
        edge(adj, k + 5, k);
        edge(adj, k + 5, next);
      }
    } else {
      for (int i = 0; i < n; ++i) {
        for (int j = 0; j < i; ++j) {
          if (n == 4 || (n == 6 && i / 2 != j / 2) || (n == 8 && Integer.bitCount(i ^ j) == 1)) {
            edge(adj, i, j);
          }
        }
      }
    }
    return adj;
  }

  static List<Integer> triangles() {
    final List<Integer> faces = new ArrayList<>();
    for (int i = 0; i < ICOSAHEDRON.length; ++i) {
      for (int j = 0; j < i; ++j) {
        if ((ICOSAHEDRON[i] & (1 << j)) != 0) {
          int common = ICOSAHEDRON[i] & ICOSAHEDRON[j] & ((1 << j) - 1);
          while (common != 0) {
            faces.add((1 << i) | (1 << j) | Integer.lowestOneBit(common));
            common &= common - 1;
          }
        }
      }
    }
    return faces;
  }

  private static int[] dual() {
    final List<Integer> faces = triangles();
    final int[] adj = new int[faces.size()];
    for (int i = 0; i < adj.length; ++i) {
      for (int j = 0; j < i; ++j) {
        if (Integer.bitCount(faces.get(i) & faces.get(j)) == 2) {
          edge(adj, i, j);
        }
      }
    }
    return adj;
  }

  // The image of the pole and the cyclic ordering of its five neighbors determine the action.
  static List<int[]> symmetries(final boolean dual, final boolean rotations) {
    final List<Integer> faces = triangles();
    final List<int[]> result = new ArrayList<>();
    for (int pole = 0; pole < 12; ++pole) {
      int neighbors = ICOSAHEDRON[pole];
      while (neighbors != 0) {
        final int first = Integer.numberOfTrailingZeros(neighbors);
        neighbors &= neighbors - 1;
        int seconds = ICOSAHEDRON[first] & ICOSAHEDRON[pole];
        while (seconds != 0) {
          final int second = Integer.numberOfTrailingZeros(seconds);
          seconds &= seconds - 1;
          final int[] p = permutation(pole, first, second);
          if (!rotations || preservesOrientation(p)) {
            result.add(dual ? onFaces(faces, p) : p);
          }
        }
      }
    }
    assert result.size() == (rotations ? 60 : 120);
    return result;
  }

  private static int[] permutation(final int pole, final int first, final int second) {
    final int[] p = new int[12];
    p[10] = pole;
    p[0] = first;
    p[1] = second;
    int used = 1 << pole;
    for (int k = 2; k < 5; ++k) {
      p[k] = Integer.numberOfTrailingZeros(ICOSAHEDRON[pole] & ICOSAHEDRON[p[k - 1]] & ~(1 << p[k - 2]));
    }
    for (int k = 0; k < 5; ++k) {
      p[k + 5] = Integer.numberOfTrailingZeros(ICOSAHEDRON[p[k]] & ICOSAHEDRON[p[(k + 1) % 5]] & ~(1 << pole));
      used |= (1 << p[k]) | (1 << p[k + 5]);
    }
    p[11] = Integer.numberOfTrailingZeros(~used);
    return p;
  }

  private static boolean oriented(final int[] p, final int i, final int j, final int k) {
    return p[10] == i && p[0] == j && p[1] == k
      || p[10] == j && p[0] == k && p[1] == i
      || p[10] == k && p[0] == i && p[1] == j;
  }

  private static boolean preservesOrientation(final int[] p) {
    for (int k = 0; k < 5; ++k) {
      final int j = (k + 1) % 5;
      if (oriented(p, 10, k, j) || oriented(p, j, k, k + 5)
        || oriented(p, j, k + 5, j + 5) || oriented(p, 11, j + 5, k + 5)) {
        return true;
      }
    }
    return false;
  }

  private static int[] onFaces(final List<Integer> faces, final int[] p) {
    final int[] image = new int[faces.size()];
    for (int i = 0; i < faces.size(); ++i) {
      int mask = 0;
      for (int t = faces.get(i); t != 0; t &= t - 1) {
        mask |= 1 << p[Integer.numberOfTrailingZeros(t)];
      }
      image[i] = faces.indexOf(mask);
    }
    return image;
  }
}
