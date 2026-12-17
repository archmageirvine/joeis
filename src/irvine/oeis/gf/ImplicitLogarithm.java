package irvine.oeis.gf;

import java.util.ArrayList;
import java.util.List;
import java.util.function.BiFunction;
import java.util.function.UnaryOperator;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * Coefficients of A(x) with [x^n] G(n,x) exp(-s(n) A(x)) = 0 for n &gt; 0.
 * The input is the logarithmic derivative of G, normalized so G(n,0) = 1.
 * @author Gregory Morse
 */
public class ImplicitLogarithm extends Sequence1 {

  private final UnaryOperator<Z> mScale;
  private final BiFunction<Z, Integer, Z> mDerivative;
  private final List<Z> mDerivativeA = new ArrayList<>();

  /**
   * Construct the series.
   * @param scale multiplier s(n)
   * @param derivative coefficient of x^(k-1) in the logarithmic derivative of G(n,x)
   */
  protected ImplicitLogarithm(final UnaryOperator<Z> scale, final BiFunction<Z, Integer, Z> derivative) {
    mScale = scale;
    mDerivative = derivative;
    mDerivativeA.add(Z.ZERO);
  }

  @Override
  public Z next() {
    final int n = mDerivativeA.size();
    final Z index = Z.valueOf(n);
    final Z scale = mScale.apply(index);
    final Z[] d = new Z[n + 1];
    for (int k = 1; k < n; ++k) {
      d[k] = mDerivative.apply(index, k).subtract(mDerivativeA.get(k).multiply(scale));
    }
    d[n] = mDerivative.apply(index, n);
    // F' = d F, with the as yet unknown term of A omitted.
    final Z[] f = ScaledExponential.coefficients(d);
    final Z[] qr = f[n].divideAndRemainder(Functions.FACTORIAL.z(n).multiply(scale));
    if (!qr[1].isZero()) {
      throw new ArithmeticException();
    }
    mDerivativeA.add(qr[0].multiply(n));
    return qr[0];
  }
}
