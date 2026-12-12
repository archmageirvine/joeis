package irvine.oeis.a354;

import irvine.math.series.RationalSeriesEnum;
import irvine.oeis.transform.BinomialPowerInverse;
import irvine.oeis.transform.InversePowerProduct;

/**
 * A354063 Product_{n&gt;=1} 1 / (1 - x^(2*n))^(a(n)/(2*n)!) = cos(x).
 * @author Gregory Morse
 */
public class A354063 extends BinomialPowerInverse {

  /** Construct the sequence. */
  public A354063() {
    super(InversePowerProduct.even(RationalSeriesEnum.COS.s()), false, 2);
  }
}
