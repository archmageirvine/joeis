package irvine.oeis.a340;

import irvine.oeis.LambdaSequence;
import irvine.oeis.TrigonometricRootProducts;
import irvine.oeis.TrigonometricRootProducts.Spectrum;

/**
 * A340557 a(n) = Product_{1&lt;=j,k&lt;=n} (4*sin(Pi*(4*j-1)/(4*n))^2 + 4*sin(Pi*(2*k-1)/(2*n))^2).
 * @author Gregory Morse
 */
public class A340557 extends LambdaSequence {

  /** Construct the sequence. */
  public A340557() {
    super(0, n -> {
      final int k = Math.toIntExact(n);
      return TrigonometricRootProducts.sums(k, Spectrum.HALF_TWISTED, k, Spectrum.TWISTED_SIN, 0);
    });
  }
}
