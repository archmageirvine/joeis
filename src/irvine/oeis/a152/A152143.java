package irvine.oeis.a152;

import irvine.math.polynomial.Polynomial;
import irvine.oeis.LambdaSequence;
import irvine.oeis.TrigonometricRootProducts;
import irvine.oeis.TrigonometricRootProducts.Spectrum;

/**
 * A152143 A sixth degree product form sequence: a(n)=Product[(1 + 4*Sin[k*Pi/n]^2 + 16*Sin[k*Pi/n]^4 + 64*Sin[k*Pi/n]^6), {k, 1, Floor[(n - 1)/2]}].
 * @author Gregory Morse
 */
public class A152143 extends LambdaSequence {

  /** Construct the sequence. */
  public A152143() {
    super(0, n -> {
      final int k = Math.toIntExact(n);
      return TrigonometricRootProducts.evaluate(k, Spectrum.DISTINCT_SIN, Polynomial.create(1, 1, 1, 1));
    });
  }
}
