package irvine.oeis.a168;

import irvine.math.polynomial.Polynomial;
import irvine.math.series.Series;
import irvine.oeis.gf.ContinuedFractionSeries;
import irvine.oeis.gf.GfSequence;

/**
 * A168441 Expansion of 1/(1-x/(1-2x/(1-4x/(1-6x/(1-8x/(1-.... (continued fraction).
 * @author Gregory Morse
 */
public class A168441 extends GfSequence {

  /** Construct the sequence. */
  public A168441() {
    super(0, Series.toQ(new ContinuedFractionSeries(k -> 1, k -> Polynomial.create(k == 1 ? 1 : 2L * (k - 1)), k -> 0)));
  }
}
