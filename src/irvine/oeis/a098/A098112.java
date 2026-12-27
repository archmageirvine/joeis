package irvine.oeis.a098;

import irvine.math.function.Functions;
import irvine.oeis.a063.A063723;

/**
 * A098112 Number of different colorings of the platonic solids allowing rotation symmetry.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A098112 extends A063723 {

  // Burnside's lemma: each cycle of faces can be colored independently.
  private static long rotations(final int order, final int faces, final int fixed) {
    long sum = 0;
    for (int k = 1; k < order; ++k) {
      sum += 1L << (fixed + (faces - fixed) * Functions.GCD.i(k, order) / order);
    }
    return sum;
  }

  private static long colorings(final int p, final int q) {
    final int e = edges(p, q);
    final int f = 2 * e / p;
    final int v = 2 * e / q;
    long sum = (1L << f) + e / 2 * (1L << (f / 2)); // identity and edge axes
    if (p == q) {
      // Each axis through a face also passes through a vertex.
      sum += f * rotations(p, f, 1);
    } else {
      sum += f / 2 * rotations(p, f, 2) + v / 2 * rotations(q, f, 0);
    }
    return sum / (2 * e);
  }

  /** Construct the sequence. */
  public A098112() {
    super(A098112::colorings);
  }
}
