package irvine.oeis.a403;

import irvine.math.graph.GraphFactory;
import irvine.math.graph.GraphUtils;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A403124 Zero forcing number of the generalized Petersen graph P(n,3).
 * @author Sean A. Irvine
 */
public class A403124 extends AbstractSequence {

  private int mN = 6;

  /** Construct the sequence. */
  public A403124() {
    super(7);
  }

  @Override
  public Z next() {
    return ++mN >= 13 ? Z.EIGHT : Z.valueOf(GraphUtils.zeroForcingNumber(GraphFactory.petersen(mN, 3)));
  }
}
