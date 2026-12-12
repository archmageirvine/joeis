package irvine.oeis.a340;

import irvine.oeis.LambdaSequence;
import irvine.oeis.TrigonometricRootProducts;
import irvine.oeis.TrigonometricRootProducts.Spectrum;

/**
 * A340291 a(n) = 4^(2*n^2) * Product_{1&lt;=j,k&lt;=n} (1 - cos(j*Pi/(2*n+1))^2 * cos(k*Pi/(2*n+1))^2).
 * @author Gregory Morse
 */
public class A340291 extends LambdaSequence {

  /** Construct the sequence. */
  public A340291() {
    super(0, n -> {
      final int k = Math.toIntExact(n);
      return TrigonometricRootProducts.products(k, Spectrum.ODD_COS, k, Spectrum.ODD_COS, -1);
    });
  }
}
