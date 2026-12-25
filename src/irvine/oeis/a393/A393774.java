package irvine.oeis.a393;

import irvine.math.polynomial.Polynomial;
import irvine.math.series.Series;
import irvine.oeis.gf.ContinuedFractionSeries;
import irvine.oeis.gf.GfSequence;

/**
 * A393774 Expansion of 1/(1 - q^2 - q^3/(1 - q^4 - q^5/(1 - q^6 - q^7/(1 - q^8 - q^9/(1 - ... ))))), a continued fraction.
 * @author Gregory Morse
 */
public class A393774 extends GfSequence {

  /** Construct the sequence. */
  public A393774() {
    super(0, Series.toQ(new ContinuedFractionSeries(k -> 2 * k + 1, k -> Polynomial.create(1), k -> 2 * k + 2)));
  }
}
