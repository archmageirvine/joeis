package irvine.oeis.a128;

import irvine.math.z.Z;
import irvine.oeis.a160.A160870;

/**
 * A128119 Transposed array of sublattice counts by index and dimension.
 * @author Gregory Morse
 */
public class A128119 extends A160870 {
  @Override
  public Z matrixElement(final int n, final int k) {
    return super.matrixElement(k, n);
  }
}
