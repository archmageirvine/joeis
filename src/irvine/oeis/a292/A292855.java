package irvine.oeis.a292;

import irvine.math.polynomial.Polynomial;
import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;
import irvine.oeis.gf.WeightedExcursionSeries;

/**
 * A292855 Expansion of 1/(1 - x - 2*x^2/(1 - 3*x^3 - 4*x^4/(1 - 5*x^5 - 6*x^6/(1 - 7*x^7 - 8*x^8/(1 - ...))))), a continued fraction.
 * @author Gregory Morse
 */
public class A292855 extends GfSequence {

  /** Construct the sequence. */
  public A292855() {
    super(0, Series.toQ(new WeightedExcursionSeries(k -> Polynomial.create(2L * k).shift(2 * k),
      h -> WeightedExcursionSeries.monomial(2L * h + 1, 2 * h + 1), false)));
  }
}
