package irvine.oeis.a353;

import irvine.math.series.RationalSeriesEnum;
import irvine.math.series.SeriesRing;
import irvine.oeis.transform.InversePowerProduct;

/**
 * A353587 Denominators of coefficients c(n) in product expansion of (tan x)/x = Product_{k&gt;=1} 1 + c(k)*x^(2k).
 * @author Gregory Morse
 */
public class A353587 extends InversePowerProduct {

  /** Construct the sequence. */
  public A353587() {
    super(even(SeriesRing.SQ.shift(RationalSeriesEnum.TAN.s(), -1)), false, (n, q) -> q.den());
  }
}
