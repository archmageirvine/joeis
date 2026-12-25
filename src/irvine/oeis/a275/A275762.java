package irvine.oeis.a275;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;
import irvine.oeis.gf.WeightedExcursionSeries;

/**
 * A275762 G.f.: 2 - x/(1+2*x - x^3/(1+2*x^2 - x^5/(1+2*x^3 - x^7/(1+2*x^4 - x^9/(1+2*x^5 - x^11/(1 - ...)))))), a continued fraction.
 * @author Gregory Morse
 */
public class A275762 extends GfSequence {

  /** Construct the sequence. */
  public A275762() {
    super(0, SQ.subtract(SQ.add(SQ.one(), SQ.one()), SQ.shift(Series.toQ(new WeightedExcursionSeries(
      k -> WeightedExcursionSeries.monomial(1, 2 * k + 1),
      h -> WeightedExcursionSeries.monomial(-2, h + 1), false)), 1)));
  }
}
