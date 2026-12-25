package irvine.oeis.a291;

import irvine.math.series.Series;
import irvine.oeis.gf.ContinuedFractionSeries;
import irvine.oeis.gf.GfSequence;

/**
 * A291147 Expansion of 1 - x/(1 - x^8/(1 - x^27/(1 - x^64/(1 - x^125/(1 - x^216/(1 - ... - x^(n^3)/(1 - ...))))))), a continued fraction.
 * @author Gregory Morse
 */
public class A291147 extends GfSequence {

  /** Construct the sequence. */
  public A291147() {
    super(0, SQ.inverse(Series.toQ(new ContinuedFractionSeries(k -> k * k * k))));
  }
}
