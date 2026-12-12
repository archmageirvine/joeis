package irvine.oeis.a340;

import irvine.oeis.LambdaSequence;
import irvine.oeis.TrigonometricRootProducts;
import irvine.oeis.TrigonometricRootProducts.Spectrum;

/**
 * A340166 a(n) = 4^(2*(n-1)^2) * Product_{1&lt;=i,j&lt;=n-1} (1 - sin(i*Pi/(2*n))^2 * sin(j*Pi/(2*n))^2).
 * @author Gregory Morse
 */
public class A340166 extends LambdaSequence {

  /** Construct the sequence. */
  public A340166() {
    super(1, n -> {
      final int k = Math.toIntExact(n);
      return TrigonometricRootProducts.products(k, Spectrum.HALF_SIN, k, Spectrum.HALF_SIN, -1);
    });
  }
}
