package irvine.oeis.a325;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.gf.ImplicitPowerSum;

/**
 * A325577 G.f. A(x) satisfies: 1 = Sum_{n&gt;=0} x^n * ((1+x)^n - A(x))^n, where A(0) = 1.
 * @author Gregory Morse
 */
public class A325577 extends ImplicitPowerSum {

  /** Construct the sequence. */
  public A325577() {
    super(Form.SHIFTED, (k, n) -> Binomial.binomial(k, n), k -> Z.ONE);
  }
}
