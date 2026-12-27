package irvine.oeis.a013;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A013640 f-vector for 20-dimensional simplicial polytope providing counterexample to unimodality conjecture.
 * @author Sean A. Irvine
 * @author Gregory Morse
 */
public class A013640 extends FiniteSequence {

  // The g-theorem: coefficient of g_i in the number of (k-1)-faces.
  static Z weight(final int d, final int k, final int i) {
    return Binomial.binomial(d + 1 - i, d + 1 - k).subtract(Binomial.binomial(i, d + 1 - k));
  }

  static Z[] faces(final int d, final Z[] g) {
    final Z[] f = new Z[d + 1];
    for (int k = 0; k <= d; ++k) {
      f[k] = Z.ZERO;
      for (int i = 0; i < g.length; ++i) {
        f[k] = f[k].add(g[i].multiply(weight(d, k, i)));
      }
    }
    return f;
  }

  private static Z[] compute() {
    // Ziegler, Lectures on Polytopes, p. 272: stack on a cyclic 20-polytope.
    // Each stacking adds binomial(20, k) k-faces for k < 19. Take the least
    // number forcing f_11 > f_12 and check whether f_13 > f_12 is still possible.
    final Z[] g = new Z[11];
    final Z drop = Binomial.binomial(20, 11).subtract(Binomial.binomial(20, 12));
    for (int n = 21; ; ++n) {
      g[0] = Z.ONE;
      for (int i = 1; i < g.length; ++i) {
        g[i] = Binomial.binomial(n - 22 + i, i);
      }
      final Z[] f = faces(20, g);
      g[1] = g[1].add(f[13].subtract(f[12]).divide(drop).add(1).max(Z.ZERO));
      final Z[] stacked = faces(20, g);
      if (stacked[14].compareTo(stacked[13]) > 0) {
        return stacked;
      }
    }
  }

  /** Construct the sequence. */
  public A013640() {
    super(-1, FINITE, compute());
  }
}
