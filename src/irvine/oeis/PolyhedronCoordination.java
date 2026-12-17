package irvine.oeis;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import irvine.math.graph.Graph;
import irvine.math.graph.GraphFactory;
import irvine.math.z.Z;

/**
 * Coordination shells of polyhedra constructed from the oriented triangular
 * faces of an octahedron or icosahedron.
 * @author Gregory Morse
 */
public abstract class PolyhedronCoordination extends FiniteSequence {

  /** Construction on the triangular mesh. */
  protected enum Form {
    ENNEACONTAHEDRON, TRIAKIS, RECTIFIED, DISDYAKIS, DELTOIDAL, RHOMBIC, PENTAGONAL, SNUB, EXPANDED, TRUNCATED
  }

  /** Location of the starting vertex in the mesh. */
  protected enum Site {
    VERTEX, FACE, EDGE, DART
  }

  private static List<Integer> mesh(final int degree) {
    final List<Integer> faces = new ArrayList<>();
    for (int k = 0; k < degree; ++k) {
      final int a = k + 1;
      final int b = (k + 1) % degree + 1;
      faces.addAll(List.of(0, a, b));
      if (degree == 4) {
        faces.addAll(List.of(5, b, a));
      } else {
        // A belt of ten triangles between the two pentagonal caps.
        faces.addAll(List.of(b, a, a + 5, b, a + 5, b + 5, 11, b + 5, a + 5));
      }
    }
    return faces;
  }

  private static int nextDart(final int i) {
    return i % 3 == 2 ? i - 2 : i + 1;
  }

  private static final class Builder {
    private final Map<Integer, Integer> mIds = new HashMap<>();
    private final List<int[]> mEdges = new ArrayList<>();

    private int id(final int label) {
      return mIds.computeIfAbsent(label, k -> mIds.size());
    }

    private void join(final int a, final int b) {
      mEdges.add(new int[] {id(a), id(b)});
    }

    private Graph build() {
      final Graph graph = GraphFactory.create(mIds.size());
      for (final int[] edge : mEdges) {
        graph.addEdge(edge[0], edge[1]);
      }
      return graph;
    }
  }

  protected PolyhedronCoordination(final int degree, final Form form, final Site start) {
    super(0, FINITE, new Z[0]);
    final List<Integer> faces = mesh(degree);
    final int size = faces.size();
    final int[] twin = new int[size];
    for (int i = 0; i < size; ++i) {
      for (int j = i + 1; j < size; ++j) {
        if (faces.get(i).equals(faces.get(nextDart(j))) && faces.get(j).equals(faces.get(nextDart(i)))) {
          twin[i] = j;
          twin[j] = i;
        }
      }
    }
    // Disjoint label ranges for vertices, faces, unoriented edges and darts.
    final Builder graph = new Builder();
    for (int i = 0; i < size; ++i) {
      final int j = nextDart(i);
      final int v = faces.get(i);
      final int f = size + i / 3;
      final int e = 2 * size + Math.min(i, twin[i]);
      final int d = 3 * size + i;
      switch (form) {
        case TRIAKIS:
          graph.join(v, faces.get(j));
          graph.join(v, f);
          break;
        case RECTIFIED:
          graph.join(e, 2 * size + Math.min(j, twin[j]));
          break;
        case DELTOIDAL:
        case DISDYAKIS:
          graph.join(v, e);
          graph.join(e, f);
          if (form == Form.DISDYAKIS) {
            graph.join(v, f);
          }
          break;
        case RHOMBIC:
          graph.join(v, f);
          break;
        case ENNEACONTAHEDRON:
          // Each edge end meets its vertex and both incident faces.
          graph.join(d, v);
          graph.join(d, f);
          graph.join(d, size + twin[i] / 3);
          break;
        case PENTAGONAL:
          // Each diagonal splits an edge square into two triangular faces.
          graph.join(d, faces.get(j));
          graph.join(d, f);
          graph.join(d, 3 * size + twin[i]);
          break;
        default:
          graph.join(d, 3 * size + nextDart(twin[i]));
          if (form != Form.TRUNCATED) {
            graph.join(d, 3 * size + j);
          }
          if (form != Form.EXPANDED) {
            graph.join(d, 3 * size + twin[i]);
          }
          break;
      }
    }
    final int[] counts = new int[size + 1];
    for (final int distance : graph.build().distanceVector(graph.mIds.get(start.ordinal() * size))) {
      ++counts[distance];
    }
    for (final int count : counts) {
      if (count != 0) {
        add(Z.valueOf(count));
      }
    }
  }
}
