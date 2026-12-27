package irvine.oeis.a013;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A013641 f-vector for simplicial polytope providing counterexample to unimodality conjecture.
 * @author Sean A. Irvine
 * @author Gregory Morse
 */
public class A013641 extends FiniteSequence {

  private static final int D = 30;

  // Macaulay's upper bound for g_(k+1) given g_k = n.
  private static Z raise(final Z n, final int k) {
    Z rem = n;
    Z sum = Z.ZERO;
    for (int i = k; rem.signum() > 0; --i) {
      int j = i;
      while (Binomial.binomial(j + 1, i).compareTo(rem) <= 0) {
        ++j;
      }
      rem = rem.subtract(Binomial.binomial(j, i));
      sum = sum.add(Binomial.binomial(j + 1, i + 1));
    }
    return sum;
  }

  private static Z[] compute() {
    // Reconstruct Ziegler's 1320-vertex example (Lectures on Polytopes, p. 273)
    // by growing g_3, taking maximal Macaulay extensions up to g_14.
    final Z[] g = new Z[D / 2 + 1];
    final Z[] u = new Z[g.length];
    final Z[] v = new Z[g.length];
    for (int i = 0; i < g.length; ++i) {
      u[i] = A013640.weight(D, 18, i).subtract(A013640.weight(D, 19, i));
      v[i] = A013640.weight(D, 20, i).subtract(A013640.weight(D, 19, i));
    }
    g[0] = Z.ONE;
    g[1] = Z.valueOf(1320 - D - 1);
    final Z max = raise(g[1], 1);
    final Z det = u[2].multiply(v[15]).subtract(u[15].multiply(v[2]));
    for (g[3] = Z.ONE; ; g[3] = g[3].add(1)) {
      for (int i = 4; i < 15; ++i) {
        g[i] = raise(g[i - 1], i - 1);
      }
      // Both u.g = f_17 - f_18 and v.g = f_19 - f_18 must be positive.
      // Eliminate g_15 to bound g_2 from below, then use v.g to bound g_15.
      Z x = Z.ZERO;
      Z y = Z.ZERO;
      for (int i = 0; i < 15; ++i) {
        if (i != 2) {
          x = x.add(u[i].multiply(g[i]));
          y = y.add(v[i].multiply(g[i]));
        }
      }
      g[2] = y.multiply(u[15]).subtract(x.multiply(v[15])).divide(det).add(1);
      if (g[2].signum() > 0 && g[2].compareTo(max) <= 0) {
        g[15] = y.add(v[2].multiply(g[2])).negate().divide(v[15]).add(1);
        if (g[15].signum() > 0 && x.add(u[2].multiply(g[2])).add(u[15].multiply(g[15])).signum() > 0
          && g[15].compareTo(raise(g[14], 14)) <= 0 && g[3].compareTo(raise(g[2], 2)) <= 0) {
          return A013640.faces(D, g);
        }
      }
    }
  }

  /** Construct the sequence. */
  public A013641() {
    super(-1, FINITE, compute());
  }
}
