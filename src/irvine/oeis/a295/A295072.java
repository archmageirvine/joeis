package irvine.oeis.a295;

import irvine.math.series.Series;
import irvine.oeis.gf.ContinuedFractionSeries;
import irvine.oeis.gf.GfSequence;

/**
 * A295072 Expansion of 1/(1 - x/(1 - x^4/(1 - x^10/(1 - x^20/(1 - x^35/(1 - ... - x^(k*(k+1)*(k+2)/6)/(1 - ...))))))), a continued fraction.
 * @author Gregory Morse
 */
public class A295072 extends GfSequence {

  /** Construct the sequence. */
  public A295072() {
    super(0, Series.toQ(new ContinuedFractionSeries(k -> k * (k + 1) * (k + 2) / 6)));
  }
}
