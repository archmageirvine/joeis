package irvine.oeis.a292;

import irvine.math.function.Functions;
import irvine.math.polynomial.Polynomial;
import irvine.math.series.Series;
import irvine.oeis.gf.ContinuedFractionSeries;
import irvine.oeis.gf.GfSequence;

/**
 * A292803 Expansion of 1/(1 + x^2/(1 + x^3/(1 + x^5/(1 + x^7/(1 + x^11/(1 + ... + x^prime(k)/(1 + ... ))))))), a continued fraction.
 * @author Gregory Morse
 */
public class A292803 extends GfSequence {

  /** Construct the sequence. */
  public A292803() {
    super(0, Series.toQ(new ContinuedFractionSeries(k -> Functions.PRIME.i(k), k -> Polynomial.create(-1), k -> 0)));
  }
}
