package irvine.oeis.a137;

import irvine.math.q.Q;
import irvine.oeis.transform.InversePowerProduct;

/**
 * A137852 G.f.: Product_{n&gt;=1} (1 + a(n)*x^n/n!) = exp(x).
 * @author Gregory Morse
 */
public class A137852 extends InversePowerProduct {

  /** Construct the sequence. */
  public A137852() {
    super(n -> n == 1 ? Q.ONE : Q.ZERO, false, InversePowerProduct::egf);
  }
}
