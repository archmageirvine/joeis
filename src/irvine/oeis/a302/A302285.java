package irvine.oeis.a302;

import irvine.math.polynomial.Polynomial;
import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;
import irvine.oeis.gf.WeightedExcursionSeries;

/**
 * A302285 Expansion of 1/(1 - x - x/(1 - 2*x - x/(1 - 3*x - x/(1 - 4*x - x/(1 - 5*x - x/(1 - ...)))))), a continued fraction.
 * @author Gregory Morse
 */
public class A302285 extends GfSequence {

  /** Construct the sequence. */
  public A302285() {
    super(0, Series.toQ(new WeightedExcursionSeries(k -> Polynomial.create(1).shift(1),
      h -> WeightedExcursionSeries.monomial(h + 1L, 1), false)));
  }
}
