package irvine.oeis.a319;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.gf.ImplicitPowerSum;

/**
 * A319467 G.f. A(x) satisfies: Sum_{n&gt;=0} x^n * ( 1/(1-x)^n - A(x) )^n = 1.
 * @author Gregory Morse
 */
public class A319467 extends ImplicitPowerSum {

  /** Construct the sequence. */
  public A319467() {
    super(Form.SHIFTED, (k, n) -> Binomial.binomial(k + n - 1, n), k -> Z.ONE);
  }
}
