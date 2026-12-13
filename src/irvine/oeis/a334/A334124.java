package irvine.oeis.a334;

import irvine.oeis.LambdaSequence;
import irvine.oeis.TrigonometricRootProducts;
import irvine.oeis.TrigonometricRootProducts.Spectrum;

/**
 * A334124 a(n) = 2^n * sqrt(Resultant(U_{2*n}(x/2), T_{2*n}(i*x/2))), where T_n(x) is a Chebyshev polynomial of the first kind, U_n(x) is a Chebyshev polynomial of the second kind and i = sqrt(-1).
 * @author Gregory Morse
 */
public class A334124 extends LambdaSequence {

  /** Construct the sequence. */
  public A334124() {
    super(0, n -> {
      final int k = Math.toIntExact(n);
      return TrigonometricRootProducts.sums(k, Spectrum.ODD_COS, k, Spectrum.HALF_TWISTED, 0);
    });
  }
}
