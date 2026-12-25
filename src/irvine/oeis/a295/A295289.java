package irvine.oeis.a295;

import irvine.math.polynomial.Polynomial;
import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;
import irvine.oeis.gf.WeightedExcursionSeries;

/**
 * A295289 Expansion of 1/(1 + x + x^2/(1 + 2*x + x^2/(1 + 3*x + x^2/(1 + 4*x + x^2/(1 + ...))))), a continued fraction.
 * @author Gregory Morse
 */
public class A295289 extends GfSequence {

  /** Construct the sequence. */
  public A295289() {
    super(0, Series.toQ(new WeightedExcursionSeries(k -> Polynomial.create(-1).shift(2),
      h -> WeightedExcursionSeries.monomial(-1L - h, 1), false)));
  }
}
