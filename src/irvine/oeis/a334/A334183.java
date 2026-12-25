package irvine.oeis.a334;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.TrigonometricRootProducts;
import irvine.oeis.TrigonometricRootProducts.Spectrum;

/**
 * A334183 Number of dimer tilings of a 2*n x 14 Moebius strip.
 * @author Gregory Morse
 */
public class A334183 extends Sequence0 {

  private int mN = -1;

  @Override
  public Z next() {
    final int n = ++mN;
    return TrigonometricRootProducts.sums(7, Spectrum.HALF_TWISTED, n, Spectrum.ODD_COS, 0);
  }
}
