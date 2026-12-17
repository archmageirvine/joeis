package irvine.oeis.a307;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.gf.ImplicitPowerSum;

/**
 * A307953 G.f. A(x) satisfies: 1 = Sum_{n&gt;=0} x^n * ((1+x)^(3*n) - A(x))^(n+1), where A(0) = 0.
 * @author Gregory Morse
 */
public class A307953 extends ImplicitPowerSum {

  /** Construct the sequence. */
  public A307953() {
    super(Form.RAISED, (k, n) -> Binomial.binomial(3 * k, n), k -> Z.ONE);
  }
}
