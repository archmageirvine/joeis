package irvine.oeis.a290;

import irvine.math.series.Series;
import irvine.oeis.gf.ContinuedFractionSeries;
import irvine.oeis.gf.GfSequence;

/**
 * A290975 Expansion of 1 - x/(1 - x^4/(1 - x^9/(1 - x^16/(1 - x^25/(1 - x^36/(1 - ... - x^(n^2)/(1 - ...))))))), a continued fraction.
 * @author Gregory Morse
 */
public class A290975 extends GfSequence {

  /** Construct the sequence. */
  public A290975() {
    super(0, SQ.inverse(Series.toQ(new ContinuedFractionSeries(k -> k * k))));
  }
}
