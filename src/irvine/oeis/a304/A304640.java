package irvine.oeis.a304;

import irvine.math.function.Functions;
import irvine.oeis.gf.ImplicitExponentialPowerSum;

/**
 * A304640 E.g.f. A(x) satisfies: 1 = Sum_{n&gt;=0} ( exp(n*x) - A(x) )^n.
 * @author Gregory Morse
 */
public class A304640 extends ImplicitExponentialPowerSum {

  /** Construct the sequence. */
  public A304640() {
    super(0, 0, Functions.FACTORIAL::z, false);
  }
}
