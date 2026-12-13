package irvine.oeis.a341;

import irvine.oeis.LambdaSequence;
import irvine.oeis.TrigonometricRootProducts;
import irvine.oeis.TrigonometricRootProducts.Spectrum;

/**
 * A341479 a(n) = Product_{1&lt;=j,k&lt;=n} (4*sin((2*j-1)*Pi/(2*n))^2 + 4*sin((2*k-1)*Pi/(2*n))^2).
 * @author Gregory Morse
 */
public class A341479 extends LambdaSequence {

  /** Construct the sequence. */
  public A341479() {
    super(0, n -> {
      final int k = Math.toIntExact(n);
      return TrigonometricRootProducts.sums(k, Spectrum.TWISTED_SIN, k, Spectrum.TWISTED_SIN, 0);
    });
  }
}
