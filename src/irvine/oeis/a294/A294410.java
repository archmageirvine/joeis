package irvine.oeis.a294;

import irvine.math.polynomial.Polynomial;
import irvine.math.series.Series;
import irvine.oeis.gf.ContinuedFractionSeries;
import irvine.oeis.gf.GfSequence;

/**
 * A294410 Expansion of 1/(1 - x/(1 - x/(1 - 2*x^2/(1 - 2*x^2/(1 - 3*x^3/(1 - 3*x^3/(1 - ...))))))), a continued fraction.
 * @author Gregory Morse
 */
public class A294410 extends GfSequence {

  /** Construct the sequence. */
  public A294410() {
    super(0, Series.toQ(new ContinuedFractionSeries(k -> (k + 1) / 2, k -> Polynomial.create((k + 1) / 2), k -> 0)));
  }
}
