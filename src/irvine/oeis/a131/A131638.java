package irvine.oeis.a131;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.gf.EgfSequence;

/**
 * A131638 Increasing binary trees having exactly two vertices with outdegree 1.
 * @author Georg Fischer
 */
public class A131638 extends EgfSequence {

  /** Construct the sequence. */
  public A131638() {
    super(1, 2, "sec(x)^2*tan(x)*(3*tan(x)-x)/2");
  }

  @Override
  protected Q q(final long n) {
    return super.q(n).divide(Z.ONE.shiftLeft(n));
  }
}
