package irvine.oeis.a306;

import irvine.math.z.Z;
import irvine.oeis.gf.FiniteExponentialKernels;
import irvine.oeis.triangle.Triangle;

/**
 * A306024 Number A(n,k) of length-n restricted growth strings (RGS) with growth &lt;= k and first element in [k]; square array A(n,k), n&gt;=0, k&gt;=0, read by antidiagonals.
 * @author Gregory Morse
 */
public class A306024 extends Triangle {

  private final FiniteExponentialKernels mKernels = new FiniteExponentialKernels();

  @Override
  protected Z compute(final int n, final int k) {
    return mKernels.moment(k, n - k);
  }
}
