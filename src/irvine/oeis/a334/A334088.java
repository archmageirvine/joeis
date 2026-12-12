package irvine.oeis.a334;

import irvine.oeis.LambdaSequence;
import irvine.oeis.TrigonometricRootProducts;
import irvine.oeis.TrigonometricRootProducts.Spectrum;

/**
 * A334088 a(n) = sqrt(Resultant(T(2*n,x/2), T(2*n,i*x/2))), where T(n,x) is a Chebyshev polynomial of the first kind and i = sqrt(-1).
 * @author Gregory Morse
 */
public class A334088 extends LambdaSequence {

  /** Construct the sequence. */
  public A334088() {
    super(0, n -> {
      final int k = Math.toIntExact(n);
      return TrigonometricRootProducts.sums(k, Spectrum.HALF_TWISTED, k, Spectrum.HALF_TWISTED, 0).shiftRight(2L * k);
    });
  }
}
