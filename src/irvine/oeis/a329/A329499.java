package irvine.oeis.a329;

import irvine.math.graph.Graph;
import irvine.math.graph.GraphFactory;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A329499 Coordination sequence for 1-skeleton of the 24-cell (or {3,4,3}).
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A329499 extends FiniteSequence {

  /** Construct the sequence. */
  public A329499() {
    super(0, FINITE, new int[0]);
    // The vertices are the roots of D4: two nonzero coordinates, each +/-1.
    final int[][] vertices = new int[24][4];
    int v = 0;
    for (int i = 1; i < 4; ++i) {
      for (int j = 0; j < i; ++j) {
        for (int signs = 0; signs < 4; ++signs) {
          vertices[v][i] = (signs & 1) == 0 ? 1 : -1;
          vertices[v++][j] = (signs & 2) == 0 ? 1 : -1;
        }
      }
    }
    final Graph graph = GraphFactory.create(v);
    for (int i = 1; i < v; ++i) {
      for (int j = 0; j < i; ++j) {
        int dot = 0;
        for (int k = 0; k < 4; ++k) {
          dot += vertices[i][k] * vertices[j][k];
        }
        if (dot == 1) {
          graph.addEdge(i, j);
        }
      }
    }
    final int[] counts = new int[v];
    for (final int d : graph.distanceVector(0)) {
      ++counts[d];
    }
    for (final int n : counts) {
      if (n != 0) {
        add(Z.valueOf(n));
      }
    }
  }
}
