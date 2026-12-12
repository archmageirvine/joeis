package irvine.oeis.a353;

import irvine.math.series.RationalSeriesEnum;
import irvine.math.series.SeriesRing;
import irvine.oeis.transform.BinomialPowerInverse;

/**
 * A353972 Product_{n&gt;=1} (1 + x^n)^(a(n)/n!) = 1 + arcsin(x).
 * @author Gregory Morse
 */
public class A353972 extends BinomialPowerInverse {

  /** Construct the sequence. */
  public A353972() {
    super(SeriesRing.SQ.add(SeriesRing.SQ.one(), RationalSeriesEnum.ASIN.s()), true, 1);
  }
}
