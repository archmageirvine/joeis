package irvine.oeis.a291;

import irvine.math.series.Series;
import irvine.oeis.gf.ContinuedFractionSeries;
import irvine.oeis.gf.GfSequence;

/**
 * A291168 Expansion of 1/(1 - x/(1 - x^32/(1 - x^243/(1 - x^1024/(1 - x^3125/(1 - x^7776/(1 - ... - x^(n^5)/(1 - ...)))))))), a continued fraction.
 * @author Gregory Morse
 */
public class A291168 extends GfSequence {

  /** Construct the sequence. */
  public A291168() {
    super(0, Series.toQ(new ContinuedFractionSeries(k -> k * k * k * k * k)));
  }
}
