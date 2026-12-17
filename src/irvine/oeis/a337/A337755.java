package irvine.oeis.a337;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.gf.ImplicitPowerSum;

/**
 * A337755 G.f. A(x) satisfies: 1 = Sum_{n&gt;=0} (n+1) * 2^n * ((1+x)^n - A(x))^n.
 * @author Gregory Morse
 */
public class A337755 extends ImplicitPowerSum {

  /** Construct the sequence. */
  public A337755() {
    super(Form.POWER, (k, n) -> Binomial.binomial(k, n), k -> Binomial.binomial(k + 1, 1).multiply(Z.valueOf(2).pow(k - 1)).divide(2));
  }
}
