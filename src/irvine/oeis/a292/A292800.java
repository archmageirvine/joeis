package irvine.oeis.a292;

import irvine.math.polynomial.Polynomial;
import irvine.math.series.Series;
import irvine.oeis.gf.ContinuedFractionSeries;
import irvine.oeis.gf.GfSequence;

/**
 * A292800 Expansion of 1/(1 - x - x^3/(1 - x^5 - x^7/(1 - x^9 - x^11/(1 - x^13 - x^15/(1 - ...))))), a continued fraction.
 * @author Gregory Morse
 */
public class A292800 extends GfSequence {

  /** Construct the sequence. */
  public A292800() {
    super(0, Series.toQ(new ContinuedFractionSeries(k -> 4 * k - 1, k -> Polynomial.create(1), k -> 4 * k + 1)));
  }
}
