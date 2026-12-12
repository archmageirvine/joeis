package irvine.oeis.a340;

import irvine.oeis.LambdaSequence;
import irvine.oeis.TrigonometricRootProducts;
import irvine.oeis.TrigonometricRootProducts.Spectrum;

/**
 * A340139 a(n) = 4^((n-2)*(n-1)) * Product_{1&lt;=i&lt;j&lt;=n-1} (1 - sin(i*Pi/(2*n))^2 * sin(j*Pi/(2*n))^2).
 * @author Gregory Morse
 */
public class A340139 extends LambdaSequence {

  /** Construct the sequence. */
  public A340139() {
    super(1, n -> {
      final int k = Math.toIntExact(n);
      return TrigonometricRootProducts.distinctProducts(k, Spectrum.HALF_SIN, -1);
    });
  }
}
