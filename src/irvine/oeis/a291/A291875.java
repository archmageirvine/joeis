package irvine.oeis.a291;

import irvine.math.series.Series;
import irvine.oeis.gf.ContinuedFractionSeries;
import irvine.oeis.gf.GfSequence;

/**
 * A291875 Expansion of 1 - x/(1 - x/(1 - x^2/(1 - x^2/(1 - x^3/(1 - x^3/(1 - x^4/(1 - x^4/ ...))))))), a continued fraction.
 * @author Gregory Morse
 */
public class A291875 extends GfSequence {

  /** Construct the sequence. */
  public A291875() {
    super(0, SQ.inverse(Series.toQ(new ContinuedFractionSeries(k -> (k + 1) / 2))));
  }
}
