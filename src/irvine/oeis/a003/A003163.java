package irvine.oeis.a003;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.gf.EgfSequence;

/**
 * A003163 Denominators of Van der Pol numbers.
 * @author Sean A. Irvine
 */
public class A003163 extends EgfSequence {

  /** Construct the sequence. */
  public A003163() {
    super(0, "x^3/(6*x*(exp(x)+1)-12*(exp(x)-1))");
  }

  protected Z res(final Q n) {
    return n.den();
  }

  @Override
  public Z a(final long n) {
    return res(q(n));
  }
}
