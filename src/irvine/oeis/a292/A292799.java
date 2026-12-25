package irvine.oeis.a292;

import irvine.math.polynomial.Polynomial;
import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;
import irvine.oeis.gf.WeightedExcursionSeries;

/**
 * A292799 Expansion of 1/(1 + x + x/(1 + x + x^2/(1 + x + x^3/(1 + x + x^4/(1 + x + x^5/(1 + ...)))))), a continued fraction.
 * @author Gregory Morse
 */
public class A292799 extends GfSequence {

  /** Construct the sequence. */
  public A292799() {
    super(0, Series.toQ(new WeightedExcursionSeries(k -> Polynomial.create(-1).shift(k),
      h -> WeightedExcursionSeries.monomial(-1, 1), false)));
  }
}
