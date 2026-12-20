package irvine.oeis.a121;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.gf.EgfSequence;

/**
 * A121357 Number of different, not necessarily connected, labeled trivalent diagrams of size n.
 * @author Sean A. Irvine
 */
public class A121357 extends Sequence0 {

  private final EgfSequence mPairs = new EgfSequence(0, "exp(x+x^2/2)");
  private final EgfSequence mTriples = new EgfSequence(0, "exp(x+x^3/3)");

  @Override
  public Z next() {
    return mPairs.next().multiply(mTriples.next());
  }
}
