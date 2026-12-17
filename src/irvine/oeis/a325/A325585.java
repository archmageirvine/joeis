package irvine.oeis.a325;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.gf.ImplicitPowerSum;

/**
 * A325585 G.f. A(x) satisfies: 1 = Sum_{n&gt;=0} x^n * ((1 + 5*x)^n - A(x))^(n+1), where A(0) = 0.
 * @author Gregory Morse
 */
public class A325585 extends ImplicitPowerSum {

  /** Construct the sequence. */
  public A325585() {
    super(Form.RAISED, (k, n) -> Binomial.binomial(k, n).multiply(Z.valueOf(5).pow(n)), k -> Z.ONE);
  }
}
