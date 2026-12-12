package irvine.oeis.a341;

import irvine.oeis.LambdaSequence;
import irvine.oeis.TrigonometricRootProducts;
import irvine.oeis.TrigonometricRootProducts.Spectrum;

/**
 * A341782 a(n) = sqrt( Product_{j=1..n} Product_{k=1..n-1} (4*sin((2*j-1)*Pi/(2*n))^2 + 4*sin(2*k*Pi/n)^2) ).
 * @author Gregory Morse
 */
public class A341782 extends LambdaSequence {

  /** Construct the sequence. */
  public A341782() {
    super(0, n -> {
      final int k = Math.toIntExact(n);
      return TrigonometricRootProducts.sums(k, Spectrum.TWISTED_SIN, k, Spectrum.DOUBLE_CIRCLE, 0).sqrt();
    });
  }
}
