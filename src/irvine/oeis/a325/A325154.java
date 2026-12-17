package irvine.oeis.a325;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.gf.ImplicitPowerSum;

/**
 * A325154 G.f. A(x) satisfies: 1 = Sum_{n&gt;=0} ((1+x)^(2*n-1) - A(x))^n.
 * @author Gregory Morse
 */
public class A325154 extends ImplicitPowerSum {

  /** Construct the sequence. */
  public A325154() {
    super(Form.POWER, (k, n) -> Binomial.binomial(2 * k - 1, n), k -> Z.ONE);
  }
}
