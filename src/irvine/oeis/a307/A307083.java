package irvine.oeis.a307;

import irvine.math.function.Functions;
import irvine.math.polynomial.Polynomial;
import irvine.math.series.Series;
import irvine.oeis.gf.ContinuedFractionSeries;
import irvine.oeis.gf.GfSequence;

/**
 * A307083 Expansion of 1/(1 - x/(1 - 3*x/(1 - 4*x/(1 - 7*x/(1 - 11*x/(1 - 18*x/(1 - ... - Lucas(k)*x/(1 - ...)))))))), a continued fraction.
 * @author Gregory Morse
 */
public class A307083 extends GfSequence {

  /** Construct the sequence. */
  public A307083() {
    super(0, Series.toQ(new ContinuedFractionSeries(k -> 1, k -> Polynomial.create(Functions.LUCAS.z(k)), k -> 0)));
  }
}
