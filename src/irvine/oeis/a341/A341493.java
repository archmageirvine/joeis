package irvine.oeis.a341;

import irvine.oeis.LambdaSequence;
import irvine.oeis.TrigonometricRootProducts;
import irvine.oeis.TrigonometricRootProducts.Spectrum;

/**
 * A341493 a(n) = ( Product_{j=1..n} Product_{k=1..n+1} (4*sin((2*j-1)*Pi/n)^2 + 4*sin((2*k-1)*Pi/(n+1))^2) )^(1/4).
 * @author Gregory Morse
 */
public class A341493 extends LambdaSequence {

  /** Construct the sequence. */
  public A341493() {
    super(0, n -> {
      final int k = Math.toIntExact(n);
      return TrigonometricRootProducts.sums(k, Spectrum.ODD_MULTIPLES, k + 1, Spectrum.ODD_MULTIPLES, 0).sqrt().sqrt();
    });
  }
}
