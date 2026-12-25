package irvine.oeis.a103;

import irvine.math.z.Z;
import irvine.oeis.TrigonometricRootProducts;
import irvine.oeis.TrigonometricRootProducts.Spectrum;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * A103999 Square array T(M,N) read by antidiagonals: number of dimer tilings of a 2M x 2N Klein bottle.
 * @author Gregory Morse
 */
public class A103999 extends UpperLeftTriangle {

  /** Construct the sequence. */
  public A103999() {
    super(0, 0, 0, 1);
  }

  @Override
  public Z matrixElement(final int m, final int n) {
    return TrigonometricRootProducts.sums(m, Spectrum.TWISTED_SIN, n, Spectrum.HALF_TWISTED, 0);
  }
}
