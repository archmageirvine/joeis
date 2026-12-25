package irvine.oeis.a334;

import irvine.math.z.Z;
import irvine.oeis.gf.FiniteExponentialKernels;
import irvine.oeis.triangle.Triangle;

/**
 * A334165 Square array A(n,k), n &gt;= 0, k &gt;= 1, read by antidiagonals: A(n,k) = exp(-1/k) * Sum_{j&gt;=0} (k*j + 1)^n / (k^j * j!).
 * @author Gregory Morse
 */
public class A334165 extends Triangle {

  private final FiniteExponentialKernels mKernels = new FiniteExponentialKernels();

  @Override
  protected Z compute(final int n, final int k) {
    return mKernels.shiftedMoment(k, n - k + 1, 1);
  }
}
