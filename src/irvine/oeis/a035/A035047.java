package irvine.oeis.a035;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.gf.GfSequence;

/**
 * A035047 Denominators of alternating sum transform (PSumSIGN) of Harmonic numbers H(n) = A001008/A002805.
 * @author Sean A. Irvine
 */
public class A035047 extends GfSequence {

  /** Construct the sequence. */
  public A035047() {
    super(1, "log(1-x)/(x^2-1)");
  }

  protected Z select(final Q n) {
    return n.den();
  }

  @Override
  public Z a(final long n) {
    return select(q(n));
  }
}
