package irvine.oeis.a296;

import irvine.math.series.Series;
import irvine.oeis.gf.ContinuedFractionSeries;
import irvine.oeis.gf.GfSequence;

/**
 * A296201 Expansion of 1/(1 - x/(1 - x/(1 - x^2/(1 - x/(1 - x^3/(1 - x/(1 - x^4/(1 - ...)))))))), a continued fraction.
 * @author Gregory Morse
 */
public class A296201 extends GfSequence {

  /** Construct the sequence. */
  public A296201() {
    super(0, Series.toQ(new ContinuedFractionSeries(k -> (k & 1) == 1 ? (k + 1) / 2 : 1)));
  }
}
