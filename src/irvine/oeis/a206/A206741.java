package irvine.oeis.a206;

import irvine.math.function.Functions;
import irvine.math.series.Series;
import irvine.oeis.gf.ContinuedFractionSeries;
import irvine.oeis.gf.GfSequence;

/**
 * A206741 G.f.: 1/(1 - x/(1 - x/(1 - x^2/(1 - x^3/(1 - x^5/(1 - x^8/(1 -...- x^Fibonacci(n)/(1 -...)))))))), a continued fraction.
 * @author Gregory Morse
 */
public class A206741 extends GfSequence {

  /** Construct the sequence. */
  public A206741() {
    super(0, Series.toQ(new ContinuedFractionSeries(k -> Functions.FIBONACCI.i(k))));
  }
}
