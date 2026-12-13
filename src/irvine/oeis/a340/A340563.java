package irvine.oeis.a340;

import irvine.oeis.LambdaSequence;
import irvine.oeis.TrigonometricRootProducts;
import irvine.oeis.TrigonometricRootProducts.Spectrum;

/**
 * A340563 a(n) = sqrt( Product_{1&lt;=j, k&lt;=n-1} (4*sin(j*Pi/n)^2 + 4*cos(k*Pi/n)^2) ).
 * @author Gregory Morse
 */
public class A340563 extends LambdaSequence {

  /** Construct the sequence. */
  public A340563() {
    super(0, n -> {
      final int k = Math.toIntExact(n);
      return TrigonometricRootProducts.sums(k, Spectrum.CIRCLE_SIN, k, Spectrum.CIRCLE_COS, 0).sqrt();
    });
  }
}
