package irvine.oeis.a337;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.gf.ImplicitPowerSum;

/**
 * A337756 G.f. A(x) satisfies: 1 = Sum_{n&gt;=0} (n+1)*(n+2)/2! * 3^n * ((1+x)^n - A(x))^n.
 * @author Gregory Morse
 */
public class A337756 extends ImplicitPowerSum {

  /** Construct the sequence. */
  public A337756() {
    super(Form.POWER, (k, n) -> Binomial.binomial(k, n), k -> Binomial.binomial(k + 2, 2).multiply(Z.valueOf(3).pow(k - 1)).divide(3));
  }
}
