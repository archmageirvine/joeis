package irvine.oeis.a352;

import irvine.math.polynomial.Polynomial;
import irvine.math.series.Series;
import irvine.math.z.Z;
import irvine.oeis.gf.GfSequence;
import irvine.oeis.gf.WeightedExcursionSeries;

/**
 * A352234 G.f.: 1/(1 + (x+x^2 + x)/(1 + (x+x^2 + x^2)/(1 + (x+x^2 + x^3)/(1 + (x+x^2 + x^4)/(1 + ...))))), a continued fraction.
 * @author Gregory Morse
 */
public class A352234 extends GfSequence {

  /** Construct the sequence. */
  public A352234() {
    super(0, Series.toQ(new WeightedExcursionSeries(A352234::weight,
      h -> Polynomial.create(0), false)));
  }

  private static Polynomial<Z> weight(final int k) {
    final Polynomial<Z> result = WeightedExcursionSeries.monomial(-1, k);
    for (int j = 1; j <= 2; ++j) {
      if (j < result.size()) {
        result.set(j, result.coeff(j).subtract(1));
      } else {
        result.add(Z.NEG_ONE);
      }
    }
    return result;
  }
}
