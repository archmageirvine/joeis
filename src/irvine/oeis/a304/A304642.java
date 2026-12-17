package irvine.oeis.a304;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.gf.ImplicitPowerSum;

/**
 * A304642 G.f. A(x) satisfies: 1 = Sum_{n&gt;=0} ( (1+x)^(n+1) - A(x) )^n.
 * @author Gregory Morse
 */
public class A304642 extends ImplicitPowerSum {

  /** Construct the sequence. */
  public A304642() {
    super(Form.POWER, (k, n) -> Binomial.binomial(k + 1, n), k -> Z.ONE);
  }
}
