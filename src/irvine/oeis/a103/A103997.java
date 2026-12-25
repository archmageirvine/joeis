package irvine.oeis.a103;

import irvine.math.z.Z;
import irvine.oeis.TrigonometricRootProducts;
import irvine.oeis.TrigonometricRootProducts.Spectrum;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * A103997 Square array T(M,N) read by antidiagonals: number of dimer tilings of a 2*M X 2*N Moebius strip.
 * @author Gregory Morse
 */
public class A103997 extends UpperLeftTriangle {

  /** Construct the sequence. */
  public A103997() {
    super(0, 0, 0, 1);
  }

  @Override
  public Z matrixElement(final int m, final int n) {
    return TrigonometricRootProducts.sums(m, Spectrum.ODD_COS, n, Spectrum.HALF_TWISTED, 0);
  }
}
