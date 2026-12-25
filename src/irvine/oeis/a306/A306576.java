package irvine.oeis.a306;

import irvine.math.polynomial.Polynomial;
import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;
import irvine.oeis.gf.WeightedExcursionSeries;

/**
 * A306576 Expansion of 1/(1 - x - 2*x/(1 - 2*x - 3*x/(1 - 3*x - 4*x/(1 - 4*x - 5*x/(1 - ...))))), a continued fraction.
 * @author Gregory Morse
 */
public class A306576 extends GfSequence {

  /** Construct the sequence. */
  public A306576() {
    super(0, Series.toQ(new WeightedExcursionSeries(k -> Polynomial.create(k + 1L).shift(1),
      h -> WeightedExcursionSeries.monomial(h + 1L, 1), false)));
  }
}
