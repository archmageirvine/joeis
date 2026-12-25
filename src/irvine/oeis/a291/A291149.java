package irvine.oeis.a291;

import irvine.math.series.Series;
import irvine.oeis.gf.ContinuedFractionSeries;
import irvine.oeis.gf.GfSequence;

/**
 * A291149 Expansion of 1/(1 - x/(1 - x^16/(1 - x^81/(1 - x^256/(1 - x^625/(1 - x^1296/(1 - ... - x^(n^4)/(1 - ...)))))))), a continued fraction.
 * @author Gregory Morse
 */
public class A291149 extends GfSequence {

  /** Construct the sequence. */
  public A291149() {
    super(0, Series.toQ(new ContinuedFractionSeries(k -> k * k * k * k)));
  }
}
