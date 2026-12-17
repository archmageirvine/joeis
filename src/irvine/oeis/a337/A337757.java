package irvine.oeis.a337;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.gf.ImplicitPowerSum;

/**
 * A337757 G.f. A(x) satisfies: 1 = Sum_{n&gt;=0} (n+1)*(n+2)*(n+3)/3! * 4^n * ((1+x)^n - A(x))^n.
 * @author Gregory Morse
 */
public class A337757 extends ImplicitPowerSum {

  /** Construct the sequence. */
  public A337757() {
    super(Form.POWER, (k, n) -> Binomial.binomial(k, n), k -> Binomial.binomial(k + 3, 3).multiply(Z.valueOf(4).pow(k - 1)).divide(4));
  }
}
