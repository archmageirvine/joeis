package irvine.oeis.a342;

import irvine.math.series.RationalSeriesEnum;
import irvine.oeis.transform.InversePowerProduct;

/**
 * A342223 Product_{n&gt;=1} 1 + a(n)*x^n = Sum_{n=-oo..oo} x^(n^2) = theta_3(x).
 * @author Gregory Morse
 */
public class A342223 extends InversePowerProduct {

  /** Construct the sequence. */
  public A342223() {
    super(RationalSeriesEnum.THETA3.s(), false, (n, q) -> integer(q));
  }
}
