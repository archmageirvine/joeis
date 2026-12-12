package irvine.oeis.a353;

import irvine.math.series.RationalSeriesEnum;
import irvine.oeis.transform.InversePowerProduct;

/**
 * A353610 Product_{n&gt;=1} (1 + a(n)*x^(2*n)/(2*n)!) = sec(x).
 * @author Gregory Morse
 */
public class A353610 extends InversePowerProduct {

  /** Construct the sequence. */
  public A353610() {
    super(even(RationalSeriesEnum.SEC.s()), false, (n, q) -> egf(2 * n, q));
  }
}
