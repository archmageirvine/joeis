package irvine.oeis.a227;

import irvine.math.series.Series;
import irvine.oeis.gf.ContinuedFractionSeries;
import irvine.oeis.gf.GfSequence;

/**
 * A227374 G.f.: 1/(1 - x*(1-x^5)/(1 - x^2*(1-x^6)/(1 - x^3*(1-x^7)/(1 - x^4*(1-x^8)/(1 - x^5*(1-x^9)/(1 - ...)))))), a continued fraction.
 * @author Gregory Morse
 */
public class A227374 extends GfSequence {

  /** Construct the sequence. */
  public A227374() {
    super(0, Series.toQ(new ContinuedFractionSeries(k -> k, k -> ContinuedFractionSeries.binomial(1, -1, k + 4), k -> 0)));
  }
}
