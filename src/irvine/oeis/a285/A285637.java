package irvine.oeis.a285;

import irvine.math.polynomial.Polynomial;
import irvine.math.series.Series;
import irvine.oeis.gf.ContinuedFractionSeries;
import irvine.oeis.gf.GfSequence;

/**
 * A285637 G.f.: 1/( (1 - x/(1 - x^2/(1 - x^3/(1 - x^4/(1 - ...))))) * (1 + x/(1 + x^2/(1 + x^3/(1 + x^4/(1 + ...))))) ), a continued fraction.
 * @author Gregory Morse
 */
public class A285637 extends GfSequence {

  /** Construct the sequence. */
  public A285637() {
    super(0, SQ.multiply(Series.toQ(new ContinuedFractionSeries(k -> k, k -> Polynomial.create(1), k -> 0)),
      Series.toQ(new ContinuedFractionSeries(k -> k, k -> Polynomial.create(-1), k -> 0))));
  }
}
