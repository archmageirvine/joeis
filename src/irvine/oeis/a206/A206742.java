package irvine.oeis.a206;

import irvine.math.function.Functions;
import irvine.math.series.Series;
import irvine.oeis.gf.ContinuedFractionSeries;
import irvine.oeis.gf.GfSequence;

/**
 * A206742 G.f.: 1/(1 - x/(1 - x^3/(1 - x^4/(1 - x^7/(1 - x^11/(1 - x^18/(1 -...- x^Lucas(n)/(1 -...)))))))), a continued fraction.
 * @author Gregory Morse
 */
public class A206742 extends GfSequence {

  /** Construct the sequence. */
  public A206742() {
    super(0, Series.toQ(new ContinuedFractionSeries(k -> Functions.LUCAS.i(k))));
  }
}
