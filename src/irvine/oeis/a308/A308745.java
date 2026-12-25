package irvine.oeis.a308;

import irvine.math.series.Series;
import irvine.oeis.gf.ContinuedFractionSeries;
import irvine.oeis.gf.GfSequence;

/**
 * A308745 Expansion of 1/(1 - x*(1 + x)/(1 - x^2*(1 + x^2)/(1 - x^3*(1 + x^3)/(1 - x^4*(1 + x^4)/(1 - ...))))), a continued fraction.
 * @author Gregory Morse
 */
public class A308745 extends GfSequence {

  /** Construct the sequence. */
  public A308745() {
    super(0, Series.toQ(new ContinuedFractionSeries(k -> k, k -> ContinuedFractionSeries.binomial(1, 1, k), k -> 0)));
  }
}
