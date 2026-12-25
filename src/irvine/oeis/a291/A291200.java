package irvine.oeis.a291;

import irvine.math.series.Series;
import irvine.oeis.gf.ContinuedFractionSeries;
import irvine.oeis.gf.GfSequence;

/**
 * A291200 Expansion of 1 - x*(1+x)/(1 + x^2*(1-x^2)/(1 - x^3*(1+x^3)/(1 + x^4*(1-x^4)/(1 - x^5*(1+x^5)/(1 - ...))))), a continued fraction.
 * @author Gregory Morse
 */
public class A291200 extends GfSequence {

  /** Construct the sequence. */
  public A291200() {
    super(0, SQ.inverse(Series.toQ(new ContinuedFractionSeries(k -> k, k -> ContinuedFractionSeries.binomial((k & 1) == 1 ? 1 : -1, 1, k), k -> 0))));
  }
}
