package irvine.oeis.a326;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.gf.ImplicitPowerSum;

/**
 * A326284 G.f. A(x) satisfies: 1 = Sum_{n&gt;=0} 4^n * ((1+x)^n - A(x))^n.
 * @author Gregory Morse
 */
public class A326284 extends ImplicitPowerSum {

  /** Construct the sequence. */
  public A326284() {
    super(Form.POWER, (k, n) -> Binomial.binomial(k, n), k -> Z.valueOf(4).pow(k - 1));
  }
}
