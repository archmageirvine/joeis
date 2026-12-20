package irvine.oeis.a008;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.gf.GfSequence;

/**
 * A008961 Numerators of Taylor series for 1/(sin x + tan x).
 * @author Sean A. Irvine
 */
public class A008961 extends GfSequence {

  /** Construct the sequence. */
  public A008961() {
    super(0, 2, "x/(sin(x)+tan(x))");
  }

  protected Z select(final Q n) {
    return n.num();
  }

  @Override
  public Z a(final long n) {
    return select(q(n));
  }
}
