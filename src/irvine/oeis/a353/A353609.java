package irvine.oeis.a353;

import irvine.math.series.RationalSeriesEnum;
import irvine.oeis.transform.InversePowerProduct;

/**
 * A353609 Product_{n&gt;=1} (1 + a(n)*x^(2*n)/(2*n)!) = cosh(x).
 * @author Gregory Morse
 */
public class A353609 extends InversePowerProduct {

  /** Construct the sequence. */
  public A353609() {
    super(even(RationalSeriesEnum.COSH.s()), false, (n, q) -> egf(2 * n, q));
  }
}
