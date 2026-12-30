package irvine.oeis.a401;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a001.A001187;

/**
 * A401097 Total number of (non-null) connected induced subgraphs in all labeled graphs on n vertices.
 * @author Gregory Morse
 */
public class A401097 extends Sequence1 {

  private final A001187 mConnected = new A001187();
  private int mN = 0;

  @Override
  public Z next() {
    ++mN;
    Z sum = Z.ZERO;
    for (int k = 1; k <= mN; ++k) {
      // Only edges within the distinguished k-set are constrained.
      final long free = (long) (mN - k) * (mN + k - 1) / 2;
      sum = sum.add(Binomial.binomial(mN, k).multiply(mConnected.a(k)).shiftLeft(free));
    }
    return sum;
  }
}
