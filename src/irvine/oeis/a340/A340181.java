package irvine.oeis.a340;

import irvine.oeis.LambdaSequence;
import irvine.oeis.TrigonometricRootProducts;
import irvine.oeis.TrigonometricRootProducts.Spectrum;

/**
 * A340181 a(n) = Product_{1&lt;=j,k,m&lt;=n} (4*sin(j*Pi/(2*n+1))^2 + 4*sin(k*Pi/(2*n+1))^2 + 4*sin(m*Pi/(2*n+1))^2).
 * @author Gregory Morse
 */
public class A340181 extends LambdaSequence {

  /** Construct the sequence. */
  public A340181() {
    super(0, n -> {
      final int k = Math.toIntExact(n);
      return TrigonometricRootProducts.tripleSums(k, Spectrum.ODD_SIN);
    });
  }
}
