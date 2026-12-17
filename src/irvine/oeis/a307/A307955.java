package irvine.oeis.a307;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.gf.ImplicitPowerSum;

/**
 * A307955 G.f. A(x) satisfies: 1 = Sum_{n&gt;=0} x^n * ((1+x)^(5*n) - A(x))^(n+1), where A(0) = 0.
 * @author Gregory Morse
 */
public class A307955 extends ImplicitPowerSum {

  /** Construct the sequence. */
  public A307955() {
    super(Form.RAISED, (k, n) -> Binomial.binomial(5 * k, n), k -> Z.ONE);
  }
}
