package irvine.oeis.a206;

import irvine.math.series.Series;
import irvine.oeis.gf.ContinuedFractionSeries;
import irvine.oeis.gf.GfSequence;

/**
 * A206738 G.f.: 1/(1 - x^2/(1 - x^5/(1 - x^8/(1 - x^11/(1 - x^14/(1 - x^17/(1 -...- x^(3*n-1)/(1 -...)))))))), a continued fraction.
 * @author Gregory Morse
 */
public class A206738 extends GfSequence {

  /** Construct the sequence. */
  public A206738() {
    super(0, Series.toQ(new ContinuedFractionSeries(k -> 3 * k - 1)));
  }
}
