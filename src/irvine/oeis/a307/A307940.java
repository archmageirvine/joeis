package irvine.oeis.a307;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.gf.ImplicitPowerSum;

/**
 * A307940 G.f. A(x) satisfies: 1 = Sum_{n&gt;=0} x^n * ((1+x)^n - A(x))^(n+1), where A(0) = 0.
 * @author Gregory Morse
 */
public class A307940 extends ImplicitPowerSum {

  /** Construct the sequence. */
  public A307940() {
    super(Form.RAISED, (k, n) -> Binomial.binomial(k, n), k -> Z.ONE);
  }
}
