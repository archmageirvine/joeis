package irvine.oeis.a317;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.gf.ImplicitPowerSum;

/**
 * A317340 G.f. A(x) satisfies: 1+x = Sum_{n&gt;=0} ((1+x)^(n+1) - A(x))^n.
 * @author Gregory Morse
 */
public class A317340 extends ImplicitPowerSum {

  /** Construct the sequence. */
  public A317340() {
    // Absorb the x on the left into the linear summand.
    super(Form.POWER, (k, n) -> k == 1 && n == 1 ? Z.ONE : Binomial.binomial(k + 1, n), k -> Z.ONE);
  }
}
