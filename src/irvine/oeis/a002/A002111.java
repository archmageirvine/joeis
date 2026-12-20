package irvine.oeis.a002;

import irvine.math.q.Q;
import irvine.oeis.gf.EgfSequence;

/**
 * A002111 Glaisher's G numbers.
 * @author Sean A. Irvine
 */
public class A002111 extends EgfSequence {

  /** Construct the sequence. */
  public A002111() {
    super(1, 2, "3/(2*(1+2*cos(x)))");
  }

  @Override
  protected Q q(final long n) {
    return super.q(n).multiply(2 * n + 1).abs();
  }
}
