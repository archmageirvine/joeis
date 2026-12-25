package irvine.oeis.a294;

import irvine.math.function.Functions;
import irvine.math.polynomial.Polynomial;
import irvine.math.series.Series;
import irvine.oeis.gf.ContinuedFractionSeries;
import irvine.oeis.gf.GfSequence;

/**
 * A294922 Expansion of 1/(1 + x/(1 + x^3/(1 + x^4/(1 + x^7/(1 + x^11/(1 + ... + x^Lucas(k)/(1 + ...))))))), a continued fraction.
 * @author Gregory Morse
 */
public class A294922 extends GfSequence {

  /** Construct the sequence. */
  public A294922() {
    super(0, Series.toQ(new ContinuedFractionSeries(k -> Functions.LUCAS.i(k), k -> Polynomial.create(-1), k -> 0)));
  }
}
