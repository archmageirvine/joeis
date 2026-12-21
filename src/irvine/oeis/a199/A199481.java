package irvine.oeis.a199;

import irvine.oeis.a000.A000201;
import irvine.oeis.gf.AlternatingPowerSeries;

/**
 * A199481 G.f. A(x) satisfies: 1-x = Sum_{n&gt;=0} (-x)^n * A(x)^[n*phi], where phi = (sqrt(5)+1)/2.
 * @author Gregory Morse
 */
public class A199481 extends AlternatingPowerSeries {

  /** Construct the sequence. */
  public A199481() {
    super(new A000201());
  }
}
