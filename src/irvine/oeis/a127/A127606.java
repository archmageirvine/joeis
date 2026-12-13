package irvine.oeis.a127;

import irvine.oeis.LambdaSequence;
import irvine.oeis.TrigonometricRootProducts;
import irvine.oeis.TrigonometricRootProducts.Spectrum;

/**
 * A127606 a(n) = 2^(2*n*n) * Product_{1&lt;=i,j&lt;=n} (cos(i*Pi/(2*n+1))^2 + sin(j*Pi/(2*n+1))^2).
 * @author Gregory Morse
 */
public class A127606 extends LambdaSequence {

  /** Construct the sequence. */
  public A127606() {
    super(0, n -> {
      final int k = Math.toIntExact(n);
      return TrigonometricRootProducts.sums(k, Spectrum.ODD_COS, k, Spectrum.ODD_SIN, 0);
    });
  }
}
