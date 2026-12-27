package irvine.oeis.a063;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A063924 Number of 3-dimensional cells in the regular 4-dimensional polytopes.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A063924 extends FiniteSequence {

  // A vertex figure {q,r} has 4q/d vertices and 2qr/d edges, by Euler's formula.
  private void append(final int dimension, final int vertices, final int p, final int q, final int r) {
    final int d = 2 * (q + r) - q * r;
    final int edges = vertices * 2 * q / d;
    final int faces = edges * r / p;
    final int cells = vertices - edges + faces;
    add(Z.valueOf(new int[] {vertices, edges, faces, cells}[dimension]));
  }

  /**
   * Construct the sequence.
   * @param dimension face dimension
   */
  protected A063924(final int dimension) {
    super(1, FINITE, new Z[0]);
    final int n = 4;
    append(dimension, n + 1, 3, 3, 3); // simplex
    append(dimension, 1 << n, 4, 3, 3); // hypercube
    append(dimension, 2 * n, 3, 3, 4); // cross-polytope
    append(dimension, 2 * n * (n - 1), 3, 4, 3); // roots of D4
    // The 600-cell has the vertices of the cross-polytope and hypercube
    // plus even permutations of (0, +/-1, +/-phi, +/-1/phi), up to scale.
    final int v = 2 * n + (1 << n) + (24 / 2) * (1 << (n - 1));
    append(3 - dimension, v, 3, 3, 5); // dual
    append(dimension, v, 3, 3, 5);
  }

  /** Construct the sequence. */
  public A063924() {
    this(3);
  }
}
