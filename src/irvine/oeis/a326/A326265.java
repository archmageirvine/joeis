package irvine.oeis.a326;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.gf.ImplicitPowerSum;

/**
 * A326265 G.f. A(x) satisfies: 1 = Sum_{n&gt;=0} ( 1/(1-x)^(5*n) - A(x) )^n.
 * @author Gregory Morse
 */
public class A326265 extends ImplicitPowerSum {

  /** Construct the sequence. */
  public A326265() {
    super(Form.POWER, (k, n) -> Binomial.binomial(5 * k + n - 1, n), k -> Z.ONE);
  }
}
