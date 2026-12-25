package irvine.oeis.a307;

import irvine.math.polynomial.Polynomial;
import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;
import irvine.oeis.gf.WeightedExcursionSeries;

/**
 * A307418 Expansion of 1/(1 - x - 2*x/(1 - 3*x - 4*x/(1 - 5*x - 6*x/(1 - 7*x - 8*x/(1 - ...))))), a continued fraction.
 * @author Gregory Morse
 */
public class A307418 extends GfSequence {

  /** Construct the sequence. */
  public A307418() {
    super(0, Series.toQ(new WeightedExcursionSeries(k -> Polynomial.create(2L * k).shift(1),
      h -> WeightedExcursionSeries.monomial(2L * h + 1, 1), false)));
  }
}
