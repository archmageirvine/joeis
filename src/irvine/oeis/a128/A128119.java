package irvine.oeis.a128;

import irvine.math.z.Z;
import irvine.oeis.a160.A160870;

/**
 * A128119 Square array T(n,m) read by antidiagonals: number of sublattices of index m in generic n-dimensional lattice.
 * @author Gregory Morse
 */
public class A128119 extends A160870 {
  @Override
  public Z matrixElement(final int n, final int k) {
    return super.matrixElement(k, n);
  }
}
