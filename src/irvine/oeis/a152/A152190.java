package irvine.oeis.a152;

import irvine.math.polynomial.Polynomial;
import irvine.oeis.LambdaSequence;
import irvine.oeis.TrigonometricRootProducts;
import irvine.oeis.TrigonometricRootProducts.Spectrum;

/**
 * A152190 a(n)=2*Product[(1 + 4*Cos[k*Pi/n]^2)*(1 + 4*Sin[k*Pi/n]^2), {k, 1, Floor[(n - 1)/2]}] - Product[(1 + 4*Sin[k*Pi/n]^2), {k, 1, Floor[(n - 1)/2]}].
 * @author Gregory Morse
 */
public class A152190 extends LambdaSequence {

  /** Construct the sequence. */
  public A152190() {
    super(0, n -> {
      final int k = Math.toIntExact(n);
      return TrigonometricRootProducts.evaluate(k, Spectrum.DISTINCT_SIN, Polynomial.create(5, 4, -1)).multiply2()
        .subtract(TrigonometricRootProducts.evaluate(k, Spectrum.DISTINCT_SIN, Polynomial.create(1, 1)));
    });
  }
}
