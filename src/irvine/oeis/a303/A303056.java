package irvine.oeis.a303;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.gf.ImplicitPowerSum;

/**
 * A303056 G.f. A(x) satisfies: 1 = Sum_{n&gt;=0} ((1+x)^n - A(x))^n.
 * @author Gregory Morse
 */
public class A303056 extends ImplicitPowerSum {

  /** Construct the sequence. */
  public A303056() {
    super(Form.POWER, (k, n) -> Binomial.binomial(k, n), k -> Z.ONE);
  }
}
