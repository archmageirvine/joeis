package irvine.oeis.a206;

import irvine.math.series.Series;
import irvine.oeis.gf.ContinuedFractionSeries;
import irvine.oeis.gf.GfSequence;

/**
 * A206739 G.f.: 1/(1 - x/(1 - x^4/(1 - x^9/(1 - x^16/(1 - x^25/(1 - x^36/(1 -...- x^(n^2)/(1 -...))))))), a continued fraction.
 * @author Gregory Morse
 */
public class A206739 extends GfSequence {

  /** Construct the sequence. */
  public A206739() {
    super(0, Series.toQ(new ContinuedFractionSeries(k -> k * k)));
  }
}
