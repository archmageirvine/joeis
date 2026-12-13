package irvine.oeis.a340;

import irvine.oeis.LambdaSequence;
import irvine.oeis.TrigonometricRootProducts;
import irvine.oeis.TrigonometricRootProducts.Spectrum;

/**
 * A340052 a(n) = Product_{1&lt;=i&lt;j&lt;=n} (4*sin(i*Pi/(2*n+1))^2 + 4*sin(j*Pi/(2*n+1))^2).
 * @author Gregory Morse
 */
public class A340052 extends LambdaSequence {

  /** Construct the sequence. */
  public A340052() {
    super(0, n -> {
      final int k = Math.toIntExact(n);
      return TrigonometricRootProducts.distinctSums(k, Spectrum.ODD_SIN);
    });
  }
}
