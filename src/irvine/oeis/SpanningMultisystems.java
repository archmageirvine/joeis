package irvine.oeis;

import java.util.HashSet;
import java.util.Set;
import java.util.function.IntPredicate;

/**
 * MM-numbers of families of multisets whose union covers an initial interval.
 * @author Gregory Morse
 */
public class SpanningMultisystems extends HeinzPartitionSequence {

  /**
   * Construct the sequence.
   * @param distinctEdges forbid repeated edges
   * @param distinctVertices forbid repeated vertices within each edge
   * @param size permitted edge sizes
   */
  public SpanningMultisystems(final boolean distinctEdges, final boolean distinctVertices, final IntPredicate size) {
    super(true, p -> accept(p, distinctEdges, distinctVertices, size));
  }

  private static boolean repeated(final int[] p) {
    for (int k = 1; k < p.length; ++k) {
      if (p[k] == p[k - 1]) {
        return true;
      }
    }
    return false;
  }

  private static boolean accept(final int[] p, final boolean distinctEdges, final boolean distinctVertices, final IntPredicate size) {
    if (distinctEdges && repeated(p)) {
      return false;
    }
    final Set<Integer> vertices = new HashSet<>();
    int max = 0;
    for (final int e : p) {
      final int[] edge = partition(e);
      if (!size.test(edge.length) || (distinctVertices && repeated(edge))) {
        return false;
      }
      for (final int v : edge) {
        max = Math.max(max, v);
        vertices.add(v);
      }
    }
    return vertices.size() == max;
  }
}
