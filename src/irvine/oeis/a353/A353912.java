package irvine.oeis.a353;

import irvine.math.series.RationalSeriesEnum;
import irvine.math.series.SeriesRing;
import irvine.oeis.transform.InversePowerProduct;

/**
 * A353912 Product_{n&gt;=1} 1 / (1 - a(n)*x^n/n!) = 1 + tanh(x).
 * @author Gregory Morse
 */
public class A353912 extends InversePowerProduct {

  /** Construct the sequence. */
  public A353912() {
    super(SeriesRing.SQ.add(SeriesRing.SQ.one(), RationalSeriesEnum.TANH.s()), true, InversePowerProduct::egf);
  }
}
