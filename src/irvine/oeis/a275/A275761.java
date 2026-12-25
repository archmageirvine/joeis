package irvine.oeis.a275;

import irvine.math.polynomial.Polynomial;
import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;
import irvine.oeis.gf.WeightedExcursionSeries;

/**
 * A275761 G.f.: 1/(1 - x/(1+2*x - x^3/(1+2*x^2 - x^5/(1+2*x^3 - x^7/(1+2*x^4 - x^9/(1 - ...)))))), a continued fraction.
 * @author Gregory Morse
 */
public class A275761 extends GfSequence {

  /** Construct the sequence. */
  public A275761() {
    super(0, Series.toQ(new WeightedExcursionSeries(k -> Polynomial.create(1).shift(2 * k - 1),
      h -> WeightedExcursionSeries.monomial(h == 0 ? 0 : -2, Math.max(1, h)), false)));
  }
}
