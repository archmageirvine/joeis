package irvine.oeis.a321;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.gf.ImplicitPowerSum;

/**
 * A321602 G.f. A(x) satisfies: 1 = Sum_{n&gt;=0} ((1+x)^(2*n) - A(x))^n.
 * @author Gregory Morse
 */
public class A321602 extends ImplicitPowerSum {

  /** Construct the sequence. */
  public A321602() {
    super(Form.POWER, (k, n) -> Binomial.binomial(2 * k, n), k -> Z.ONE);
  }
}
