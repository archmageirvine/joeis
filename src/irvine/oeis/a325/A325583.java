package irvine.oeis.a325;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.gf.ImplicitPowerSum;

/**
 * A325583 G.f. A(x) satisfies: 1 = Sum_{n&gt;=0} x^n * ((1 + 3*x)^n - A(x))^(n+1), where A(0) = 0.
 * @author Gregory Morse
 */
public class A325583 extends ImplicitPowerSum {

  /** Construct the sequence. */
  public A325583() {
    super(Form.RAISED, (k, n) -> Binomial.binomial(k, n).multiply(Z.valueOf(3).pow(n)), k -> Z.ONE);
  }
}
