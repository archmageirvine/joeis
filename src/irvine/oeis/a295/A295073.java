package irvine.oeis.a295;

import irvine.math.series.Series;
import irvine.oeis.gf.ContinuedFractionSeries;
import irvine.oeis.gf.GfSequence;

/**
 * A295073 Expansion of 1/(1 - x/(1 - x^5/(1 - x^14/(1 - x^30/(1 - x^55/(1 - ... - x^(k*(k+1)*(2*k+1)/6)/(1 - ...))))))), a continued fraction.
 * @author Gregory Morse
 */
public class A295073 extends GfSequence {

  /** Construct the sequence. */
  public A295073() {
    super(0, Series.toQ(new ContinuedFractionSeries(k -> k * (k + 1) * (2 * k + 1) / 6)));
  }
}
