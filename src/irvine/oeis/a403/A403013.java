package irvine.oeis.a403;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A403013 Numbers k such that lambda_k == -(a - 1 + a^(-1)) (mod a^2 + a^(-2)), where Sum_{k&gt;=0} lambda_k*q^k = Product_{j&gt;=1} (1 - q^j)/((1 - a*q^j)*(1 - q^j/a)) is the crank generating function.
 * @author Sean A. Irvine, Gregory Morse
 */
public class A403013 extends FiniteSequence {

  A403013(final boolean eighthRoot, final int rational, final int radical) {
    super(1, FINITE, new Z[0]);
    // Chan proved the completeness of Ramanujan's tables 5, 7 and 9.
    // Work through degree 200 with coefficients u + v*sqrt(2).
    final long[] u = new long[201];
    final long[] v = new long[u.length];
    u[0] = 1;
    for (int j = 1; j < u.length; ++j) {
      // Multiply by (1-q^j)/(1-c*q^j+q^(2j)), c = a+1/a = sqrt(2) or 1.
      for (int n = u.length - 1; n >= j; --n) {
        u[n] -= u[n - j];
        v[n] -= v[n - j];
      }
      for (int n = j; n < u.length; ++n) {
        u[n] += eighthRoot ? 2 * v[n - j] : u[n - j];
        v[n] += eighthRoot ? u[n - j] : v[n - j];
        if (n >= 2 * j) {
          u[n] -= u[n - 2 * j];
          v[n] -= v[n - 2 * j];
        }
      }
    }
    for (int n = 1; n < u.length; ++n) {
      if (u[n] == rational && v[n] == radical) {
        add(Z.valueOf(n));
      }
    }
  }

  /** Construct the sequence. */
  public A403013() {
    this(true, 1, -1);
  }
}
