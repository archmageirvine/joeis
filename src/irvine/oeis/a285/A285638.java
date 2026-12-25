package irvine.oeis.a285;

import irvine.math.polynomial.Polynomial;
import irvine.math.series.Series;
import irvine.oeis.gf.ContinuedFractionSeries;
import irvine.oeis.gf.GfSequence;

/**
 * A285638 G.f.: (1 - x/(1 - x^2/(1 - x^3/(1 - x^4/(1 - ...))))) * (1 + x/(1 + x^2/(1 + x^3/(1 + x^4/(1 + ...))))), a continued fraction.
 * @author Gregory Morse
 */
public class A285638 extends GfSequence {

  /** Construct the sequence. */
  public A285638() {
    super(0, SQ.inverse(SQ.multiply(Series.toQ(new ContinuedFractionSeries(k -> k, k -> Polynomial.create(1), k -> 0)),
      Series.toQ(new ContinuedFractionSeries(k -> k, k -> Polynomial.create(-1), k -> 0)))));
  }
}
