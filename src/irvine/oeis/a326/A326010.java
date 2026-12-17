package irvine.oeis.a326;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.gf.ImplicitPowerSum;

/**
 * A326010 G.f. A(x) satisfies: 0 = Sum_{n&gt;=1} n * ((1+x)^n - A(x))^n.
 * @author Gregory Morse
 */
public class A326010 extends ImplicitPowerSum {

  /** Construct the sequence. */
  public A326010() {
    super(Form.POWER, (k, n) -> Binomial.binomial(k, n), Z::valueOf);
  }
}
