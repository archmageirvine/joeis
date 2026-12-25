package irvine.oeis.a334;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.TrigonometricRootProducts;
import irvine.oeis.TrigonometricRootProducts.Spectrum;

/**
 * A334181 Number of dimer tilings of a 2*n x 10 Moebius strip.
 * @author Gregory Morse
 */
public class A334181 extends Sequence0 {

  private int mN = -1;

  @Override
  public Z next() {
    final int n = ++mN;
    return TrigonometricRootProducts.sums(5, Spectrum.HALF_TWISTED, n, Spectrum.ODD_COS, 0);
  }
}
