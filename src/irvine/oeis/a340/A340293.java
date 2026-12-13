package irvine.oeis.a340;

import irvine.oeis.LambdaSequence;
import irvine.oeis.TrigonometricRootProducts;
import irvine.oeis.TrigonometricRootProducts.Spectrum;

/**
 * A340293 a(n) = 4^((n-1)*n) * Product_{1&lt;=j&lt;k&lt;=n} (1 - sin(j*Pi/(2*n+1))^2 * sin(k*Pi/(2*n+1))^2).
 * @author Gregory Morse
 */
public class A340293 extends LambdaSequence {

  /** Construct the sequence. */
  public A340293() {
    super(0, n -> {
      final int k = Math.toIntExact(n);
      return TrigonometricRootProducts.distinctProducts(k, Spectrum.ODD_SIN, -1);
    });
  }
}
