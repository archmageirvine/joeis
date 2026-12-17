package irvine.oeis.a304;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.gf.ImplicitPowerSum;

/**
 * A304639 G.f. A(x) satisfies: 1 = Sum_{n&gt;=0} ( 1/(1-x)^n - A(x) )^n.
 * @author Gregory Morse
 */
public class A304639 extends ImplicitPowerSum {

  /** Construct the sequence. */
  public A304639() {
    super(Form.POWER, (k, n) -> Binomial.binomial(k + n - 1, n), k -> Z.ONE);
  }
}
