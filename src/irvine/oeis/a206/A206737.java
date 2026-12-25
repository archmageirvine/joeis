package irvine.oeis.a206;

import irvine.math.series.Series;
import irvine.oeis.gf.ContinuedFractionSeries;
import irvine.oeis.gf.GfSequence;

/**
 * A206737 G.f.: 1/(1 - x/(1 - x^4/(1 - x^7/(1 - x^10/(1 - x^13/(1 - x^16/(1 -...- x^(3*n-2)/(1 -...)))))))), a continued fraction.
 * @author Gregory Morse
 */
public class A206737 extends GfSequence {

  /** Construct the sequence. */
  public A206737() {
    super(0, Series.toQ(new ContinuedFractionSeries(k -> 3 * k - 2)));
  }
}
