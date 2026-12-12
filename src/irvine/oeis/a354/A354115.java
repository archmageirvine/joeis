package irvine.oeis.a354;

import irvine.math.series.RationalSeriesEnum;
import irvine.math.series.SeriesRing;
import irvine.oeis.transform.BinomialPowerInverse;

/**
 * A354115 Product_{n&gt;=1} 1 / (1 - x^n)^(a(n)/n!) = 1 + arcsin(x).
 * @author Gregory Morse
 */
public class A354115 extends BinomialPowerInverse {

  /** Construct the sequence. */
  public A354115() {
    super(SeriesRing.SQ.add(SeriesRing.SQ.one(), RationalSeriesEnum.ASIN.s()), false, 1);
  }
}
