package irvine.oeis.a068;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A068579 Let phi_m(x) = phi(phi(...(phi(x))...)) m times; sequence gives values of k such that phi_3(k) = tau(k).
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A068579 extends FiniteSequence {

  /**
   * Construct the sequence.
   * @param iterations number of totient applications, at most 5
   */
  protected A068579(final int iterations) {
    super(1, FINITE, new Z[0]);
    // tau(n) < 4*cuberoot(n) (A146747). If R = max_{t<=n} t/phi(t)
    // then n < 8*R^(3m/2). At 19# we have R < 6 and 8*6^7.5 < 19#.
    // Thereafter each new primorial grows faster than R^7.5, so R < 6
    // suffices for all possible solutions.
    final int limit = (int) Math.ceil(8 * Math.pow(6, 1.5 * iterations));
    final int cutoff = (int) Math.ceil(Math.cbrt(64.0 * limit));
    final int[] phi = new int[limit + 1];
    for (int n = 1; n <= limit; ++n) {
      phi[n] = n;
    }
    for (int n = 1; n <= limit; ++n) {
      if (n > 1 && phi[n] == n) {
        for (int k = n; k <= limit; k += n) {
          phi[k] -= phi[k] / n;
        }
      }
      int v = n;
      for (int j = 0; j < iterations; ++j) {
        v = phi[v];
      }
      if (v <= cutoff && (long) v * v * v < 64L * n && Functions.SIGMA0.i(n) == v) {
        add(Z.valueOf(n));
      }
    }
  }

  /** Construct the sequence. */
  public A068579() {
    this(3);
  }
}
