package irvine.oeis.a304;

import irvine.math.function.Functions;
import irvine.oeis.gf.ImplicitExponentialPowerSum;

/**
 * A304641 E.g.f. A(x) satisfies: 1 = Sum_{n&gt;=0} ( exp((n+1)*x) - A(x) )^n.
 * @author Gregory Morse
 */
public class A304641 extends ImplicitExponentialPowerSum {

  /** Construct the sequence. */
  public A304641() {
    super(1, 0, Functions.FACTORIAL::z, false);
  }
}
