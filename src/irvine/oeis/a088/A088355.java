package irvine.oeis.a088;

import irvine.math.polynomial.Polynomial;
import irvine.math.series.Series;
import irvine.oeis.gf.ContinuedFractionSeries;
import irvine.oeis.gf.GfSequence;

/**
 * A088355 G.f.: A(x) = 1/(1-x - x/(1-x - x^2/(1-x - x^3/(1-x - x^4/(1-x - x^5/(...)))))), a continued fraction.
 * @author Gregory Morse
 */
public class A088355 extends GfSequence {

  /** Construct the sequence. */
  public A088355() {
    super(0, Series.toQ(new ContinuedFractionSeries(k -> k, k -> Polynomial.create(1), k -> 1)));
  }
}
