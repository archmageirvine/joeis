package irvine.oeis.a291;

import irvine.math.series.Series;
import irvine.oeis.gf.ContinuedFractionSeries;
import irvine.oeis.gf.GfSequence;

/**
 * A291146 Expansion of 1/(1 - x/(1 - x^8/(1 - x^27/(1 - x^64/(1 - x^125/(1 - x^216/(1 - ... - x^(n^3)/(1 - ...)))))))), a continued fraction.
 * @author Gregory Morse
 */
public class A291146 extends GfSequence {

  /** Construct the sequence. */
  public A291146() {
    super(0, Series.toQ(new ContinuedFractionSeries(k -> k * k * k)));
  }
}
