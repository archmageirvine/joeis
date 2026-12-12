package irvine.oeis.a341;

import irvine.oeis.LambdaSequence;
import irvine.oeis.TrigonometricRootProducts;
import irvine.oeis.TrigonometricRootProducts.Spectrum;

/**
 * A341478 a(n) = sqrt( Product_{1&lt;=j&lt;=n-1} Product_{1&lt;=k&lt;=n} (4*sin(j*Pi/n)^2 + 4*sin((2*k-1)*Pi/(2*n))^2) ).
 * @author Gregory Morse
 */
public class A341478 extends LambdaSequence {

  /** Construct the sequence. */
  public A341478() {
    super(0, n -> {
      final int k = Math.toIntExact(n);
      return TrigonometricRootProducts.sums(k, Spectrum.CIRCLE_SIN, k, Spectrum.TWISTED_SIN, 0).sqrt();
    });
  }
}
