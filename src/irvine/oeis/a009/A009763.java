package irvine.oeis.a009;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.oeis.gf.EgfSequence;

/**
 * A009763 a(n) is (n+1)!*(n+2)! times Gregory's coefficient G_n, the coefficient of x^n in 1/log(1-x).
 * @author Sean A. Irvine
 */
public class A009763 extends EgfSequence {

  /** Construct the sequence. */
  public A009763() {
    super(0, "x/log(1-x)");
  }

  @Override
  protected Q q(final long n) {
    return super.q(n + 1).multiply(Functions.FACTORIAL.z(n + 2));
  }
}
