package irvine.oeis.a073;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.oeis.gf.EgfSequence;

/**
 * A073178 a(n) = n!^2 times coefficient of x^n in e^(x*(3-x)/2/(1-x))/(1-x)^(1/2).
 * @author Sean A. Irvine
 */
public class A073178 extends EgfSequence {

  /** Construct the sequence. */
  public A073178() {
    super(0, "exp(x*(3-x)/(2*(1-x)))/sqrt(1-x)");
  }

  @Override
  protected Q q(final long n) {
    return super.q(n).multiply(Functions.FACTORIAL.z(n));
  }
}
