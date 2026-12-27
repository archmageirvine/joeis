package irvine.oeis.a385;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A385895 Table read by rows: T(n, k) = T(n, k-1) + m * T(n-1, n-k) for k &gt; 1, T(n, 1) = T(n-1, n-1), and T(n, 0) = 0^n, for m = 2.
 * @author Gregory Morse
 */
public class A385895 extends Triangle {

  @Override
  protected Z compute(final int n, final int k) {
    if (k == 0) {
      return n == 0 ? Z.ONE : Z.ZERO;
    }
    return k == 1 ? get(n - 1, n - 1) : get(n, k - 1).add(get(n - 1, n - k).multiply2());
  }

  /** Construct the sequence. */
  public A385895() {
    super(0);
  }
}
