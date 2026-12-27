package irvine.oeis.a049;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A049011 Composite numbers k such that number of composite d with 3 &lt; d &lt; k, gcd(k, d) = 1, is pi(k).
 * @author Sean A. Irvine
 * @author Gregory Morse
 */
public class A049011 extends FiniteSequence {

  /**
   * Construct the sequence.
   * @param includeOne count nonprimes rather than composites
   */
  protected A049011(final boolean includeOne) {
    super(1, FINITE, new Z[0]);
    // For n >= 10^6, Rosser and Schoenfeld (3.2), (3.42) give
    // n / phi(n) < 0.41 log(n), pi(n) < 1.11 n / log(n).
    final int[] phi = new int[1000000];
    final int[] omega = new int[phi.length];
    for (int k = 1; k < phi.length; ++k) {
      phi[k] = k;
    }
    int pi = 0;
    for (int n = 2; n < phi.length; ++n) {
      if (phi[n] == n) {
        ++pi;
        for (int k = n; k < phi.length; k += n) {
          phi[k] -= phi[k] / n;
          ++omega[k];
        }
      } else if (phi[n] - (pi - omega[n]) - (includeOne ? 0 : 1) == pi) {
        add(Z.valueOf(n));
      }
    }
  }

  /** Construct the sequence. */
  public A049011() {
    this(false);
  }
}
