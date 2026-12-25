package irvine.oeis.a227;

import irvine.math.series.Series;
import irvine.oeis.gf.ContinuedFractionSeries;
import irvine.oeis.gf.GfSequence;

/**
 * A227360 G.f.: 1/(1 - x*(1-x^3)/(1 - x^2*(1-x^4)/(1 - x^3*(1-x^5)/(1 - x^4*(1-x^6)/(1 - ...))))), a continued fraction.
 * @author Gregory Morse
 */
public class A227360 extends GfSequence {

  /** Construct the sequence. */
  public A227360() {
    super(0, Series.toQ(new ContinuedFractionSeries(k -> k, k -> ContinuedFractionSeries.binomial(1, -1, k + 2), k -> 0)));
  }
}
