package irvine.oeis.a354;

import irvine.math.series.RationalSeriesEnum;
import irvine.math.series.SeriesRing;
import irvine.oeis.transform.BinomialPowerInverse;

/**
 * A354055 Product_{n&gt;=1} 1 / (1 - x^n)^(a(n)/n!) = 1 + sin(x).
 * @author Gregory Morse
 */
public class A354055 extends BinomialPowerInverse {

  /** Construct the sequence. */
  public A354055() {
    super(SeriesRing.SQ.add(SeriesRing.SQ.one(), RationalSeriesEnum.SIN.s()), false, 1);
  }
}
