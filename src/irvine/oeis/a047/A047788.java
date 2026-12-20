package irvine.oeis.a047;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.gf.EgfSequence;

/**
 * A047788 Numerators of Glaisher's I-numbers.
 * @author Sean A. Irvine
 */
public class A047788 extends EgfSequence {

  /** Construct the sequence. */
  public A047788() {
    super(0, 2, "3/(2+4*cosh(x))");
  }

  protected Z select(final Q n) {
    return n.num().abs();
  }

  @Override
  public Z a(final long n) {
    return select(q(n));
  }
}
