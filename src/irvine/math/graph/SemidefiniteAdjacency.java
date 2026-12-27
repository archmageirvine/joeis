package irvine.math.graph;

import java.util.Arrays;
import java.util.function.Predicate;

import irvine.math.function.Functions;
import irvine.math.matrix.DefaultMatrix;
import irvine.math.nauty.GenerateGraphs;
import irvine.math.q.Q;
import irvine.math.z.Z;

/**
 * Positive semidefiniteness and labeled counts for matrices of the form 2I +/- A.
 * @author Gregory Morse
 */
public final class SemidefiniteAdjacency {

  private SemidefiniteAdjacency() { }

  /**
   * Test a symmetric matrix by taking successive Schur complements.
   * @param matrix symmetric matrix
   * @return whether the matrix is positive semidefinite
   */
  public static boolean is(final DefaultMatrix<Q> matrix) {
    final int n = (int) matrix.rows();
    final Q[][] a = new Q[n][n];
    for (int i = 0; i < n; ++i) {
      for (int j = i; j < n; ++j) {
        a[i][j] = matrix.get(i, j);
      }
    }
    for (int k = 0; k < n; ++k) {
      if (a[k][k].signum() < 0) {
        return false;
      }
      for (int i = k + 1; i < n; ++i) {
        if (!a[k][i].isZero()) {
          // A zero pivot can only occur in an all-zero row.
          if (a[k][k].isZero()) {
            return false;
          }
          final Q scale = a[k][i].divide(a[k][k]);
          for (int j = i; j < n; ++j) {
            a[i][j] = a[i][j].subtract(scale.multiply(a[k][j]));
          }
        }
      }
    }
    return true;
  }

  /**
   * Count labeled graphs by number of edges, testing just one representative per orbit.
   * @param n order
   * @param sign off-diagonal entry on edges
   * @param maxEdges maximum number of edges
   * @param test permutation-invariant test for 2I +/- A
   * @return counts by number of edges
   */
  public static Z[] counts(final int n, final Q sign, final int maxEdges, final Predicate<DefaultMatrix<Q>> test) {
    final Z[] counts = new Z[maxEdges + 1];
    Arrays.fill(counts, Z.ZERO);
    final Z factorial = Functions.FACTORIAL.z(n);
    final GenerateGraphs gg = new GenerateGraphs(1);
    gg.setVertices(n);
    gg.setMinEdges(0);
    gg.setMaxEdges(maxEdges);
    gg.setConnectionLevel(0);
    gg.setProcessor(graph -> {
      final DefaultMatrix<Q> matrix = new DefaultMatrix<>(n, n, Q.ZERO);
      for (int i = 0; i < n; ++i) {
        matrix.set(i, i, Q.TWO);
        for (int j = i + 1; j < n; ++j) {
          if (graph.isAdjacent(i, j)) {
            matrix.set(i, j, sign);
            matrix.set(j, i, sign);
          }
        }
      }
      if (test.test(matrix)) {
        final int edges = graph.size();
        counts[edges] = counts[edges].add(factorial.divide(GraphUtils.automorphismSize(graph)));
      }
    });
    gg.sanitizeParams();
    gg.run(0, 0, 0);
    return counts;
  }
}
