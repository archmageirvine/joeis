package irvine.oeis.a000;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.gf.EgfSequence;

/**
 * A000965 Numerators of expansion of e.g.f. sinh(x) / sin(x) (even powers only).
 * @author Sean A. Irvine
 */
public class A000965 extends EgfSequence {

  /** Construct the sequence. */
  public A000965() {
    super(0, 2, "sinh(x)/sin(x)");
  }

  protected Z select(final Q n) {
    return n.num();
  }

  @Override
  public Z a(final long n) {
    return select(q(n));
  }
}
