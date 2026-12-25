package irvine.oeis.a360;

import irvine.math.polynomial.Polynomial;
import irvine.math.series.Series;
import irvine.oeis.gf.ContinuedFractionSeries;
import irvine.oeis.gf.GfSequence;

/**
 * A360304 Expansion of 1/sqrt(1 - 4*1*x/(1 - 4*2*x/(1 - 4*3*x/(1 - 4*4*x/(1 - 4*5*x/(1 - ...)))))), a continued fraction.
 * @author Gregory Morse
 */
public class A360304 extends GfSequence {

  /** Construct the sequence. */
  public A360304() {
    super(0, SQ.sqrt(Series.toQ(new ContinuedFractionSeries(k -> 1, k -> Polynomial.create(4L * k), k -> 0))));
  }
}
