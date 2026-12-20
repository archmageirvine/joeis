package irvine.oeis.a337;

import irvine.math.graph.GracefulLabelings;
import irvine.math.graph.GraphFactory;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A337796 Total number of graceful labelings of the n X n grid graph.
 * @author Georg Fischer
 */
public class A337796 extends Sequence1 {

  private int mN = 0;

  @Override
  public Z next() {
    ++mN;
    return GracefulLabelings.total(GraphFactory.grid(mN, mN));
  }
}
