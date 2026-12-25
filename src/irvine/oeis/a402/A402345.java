package irvine.oeis.a402;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.TrigonometricRootProducts;
import irvine.oeis.TrigonometricRootProducts.Spectrum;

/**
 * A402345 Number of domino tilings of a 2n X 2n cylindrical grid.
 * @author Gregory Morse
 */
public class A402345 extends Sequence0 {

  private int mN = -1;

  @Override
  public Z next() {
    final int n = ++mN;
    return TrigonometricRootProducts.sums(n, Spectrum.ODD_COS, n, Spectrum.TWISTED_SIN, 0);
  }
}
