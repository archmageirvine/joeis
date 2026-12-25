package irvine.oeis.a292;

import irvine.math.polynomial.Polynomial;
import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;
import irvine.oeis.gf.WeightedExcursionSeries;

/**
 * A292854 Expansion of 1/(1 + x + x/(1 + x^2 + x^2/(1 + x^3 + x^3/(1 + x^4 + x^4/(1 + ...))))), a continued fraction.
 * @author Gregory Morse
 */
public class A292854 extends GfSequence {

  /** Construct the sequence. */
  public A292854() {
    super(0, Series.toQ(new WeightedExcursionSeries(k -> Polynomial.create(-1).shift(k),
      h -> WeightedExcursionSeries.monomial(-1, h + 1), false)));
  }
}
