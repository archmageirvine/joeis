package irvine.oeis.a127;

import irvine.oeis.LambdaSequence;
import irvine.oeis.TrigonometricRootProducts;
import irvine.oeis.TrigonometricRootProducts.Spectrum;

/**
 * A127605 a(n) = 2^(2*n*n) * Product_{i=1..n} Product_{j=1..n} (sin(i*Pi/(2*n+1))^2 + sin(j*Pi/(2*n+1))^2).
 * @author Gregory Morse
 */
public class A127605 extends LambdaSequence {

  /** Construct the sequence. */
  public A127605() {
    super(0, n -> {
      final int k = Math.toIntExact(n);
      return TrigonometricRootProducts.sums(k, Spectrum.ODD_SIN, k, Spectrum.ODD_SIN, 0);
    });
  }
}
