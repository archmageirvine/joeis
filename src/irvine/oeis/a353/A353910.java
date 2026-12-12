package irvine.oeis.a353;

import irvine.math.series.RationalSeriesEnum;
import irvine.math.series.SeriesRing;
import irvine.oeis.transform.InversePowerProduct;

/**
 * A353910 Product_{n&gt;=1} 1 / (1 - a(n)*x^n/n!) = 1 + sinh(x).
 * @author Gregory Morse
 */
public class A353910 extends InversePowerProduct {

  /** Construct the sequence. */
  public A353910() {
    super(SeriesRing.SQ.add(SeriesRing.SQ.one(), RationalSeriesEnum.SINH.s()), true, InversePowerProduct::egf);
  }
}
