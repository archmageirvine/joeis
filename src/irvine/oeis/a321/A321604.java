package irvine.oeis.a321;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.gf.ImplicitPowerSum;

/**
 * A321604 G.f. A(x) satisfies: 1 = Sum_{n&gt;=0} ((1+x)^(4*n) - A(x))^n.
 * @author Gregory Morse
 */
public class A321604 extends ImplicitPowerSum {

  /** Construct the sequence. */
  public A321604() {
    super(Form.POWER, (k, n) -> Binomial.binomial(4 * k, n), k -> Z.ONE);
  }
}
