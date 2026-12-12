package irvine.oeis.a341;

import irvine.oeis.LambdaSequence;
import irvine.oeis.TrigonometricRootProducts;
import irvine.oeis.TrigonometricRootProducts.Spectrum;

/**
 * A341535 a(n) = sqrt(Product_{1&lt;=j,k&lt;=n} (4*sin((2*j-1)*Pi/(2*n))^2 + 4*sin((2*k-1)*Pi/n)^2)).
 * @author Gregory Morse
 */
public class A341535 extends LambdaSequence {

  /** Construct the sequence. */
  public A341535() {
    super(0, n -> {
      final int k = Math.toIntExact(n);
      return TrigonometricRootProducts.sums(k, Spectrum.TWISTED_SIN, k, Spectrum.ODD_MULTIPLES, 0).sqrt();
    });
  }
}
