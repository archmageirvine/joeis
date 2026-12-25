package irvine.oeis.a299;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.base.UniformHypergraphCounts;

/**
 * A299353 Number of labeled connected uniform hypergraphs spanning n vertices.
 * @author Gregory Morse
 */
public class A299353 extends Sequence0 {

  private final UniformHypergraphCounts mCounts = new UniformHypergraphCounts();
  private int mN = -1;

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ONE;
    }
    Z total = Z.ZERO;
    for (int k = 1; k <= mN; ++k) {
      total = total.add(mCounts.connected(mN, k));
    }
    return total;
  }
}
