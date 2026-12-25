package irvine.oeis.a307;

import irvine.math.function.Functions;
import irvine.math.polynomial.Polynomial;
import irvine.math.series.Series;
import irvine.oeis.gf.ContinuedFractionSeries;
import irvine.oeis.gf.GfSequence;

/**
 * A307082 Expansion of 1/(1 - x/(1 - x/(1 - 2*x/(1 - 3*x/(1 - 5*x/(1 - 8*x/(1 - ... - Fibonacci(k)*x/(1 - ...)))))))), a continued fraction.
 * @author Gregory Morse
 */
public class A307082 extends GfSequence {

  /** Construct the sequence. */
  public A307082() {
    super(0, Series.toQ(new ContinuedFractionSeries(k -> 1, k -> Polynomial.create(Functions.FIBONACCI.z(k)), k -> 0)));
  }
}
