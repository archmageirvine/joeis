package irvine.oeis.a290;

import irvine.math.series.Series;
import irvine.oeis.gf.ContinuedFractionSeries;
import irvine.oeis.gf.GfSequence;

/**
 * A290976 Expansion of 1 - x/(1 - x^3/(1 - x^6/(1 - x^10/(1 - x^15/(1 - x^21/(1 - ... - x^(n*(n+1)/2)/(1 - ...))))))), a continued fraction.
 * @author Gregory Morse
 */
public class A290976 extends GfSequence {

  /** Construct the sequence. */
  public A290976() {
    super(0, SQ.inverse(Series.toQ(new ContinuedFractionSeries(k -> k * (k + 1) / 2))));
  }
}
