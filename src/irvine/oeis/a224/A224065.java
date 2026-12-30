package irvine.oeis.a224;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a000.A000088;
import irvine.oeis.a001.A001349;
import irvine.oeis.memory.MemorySequence;

/**
 * A224065 Triangular array read by rows.  T(n,k) is the number of size k connected components over all simple unlabeled graphs with n nodes; n&gt;=1,1&lt;=k&lt;=n.
 * @author Gregory Morse
 */
public class A224065 extends Sequence1 {

  private final MemorySequence mGraphs = MemorySequence.cachedSequence(new A000088());
  private final MemorySequence mConnected = MemorySequence.cachedSequence(new A001349());
  private int mN = 0;
  private int mK = 0;

  @Override
  public Z next() {
    if (++mK > mN) {
      ++mN;
      mK = 1;
    }
    // Count graphs containing at least j copies of a specified component.
    Z sum = Z.ZERO;
    for (int r = mN - mK; r >= 0; r -= mK) {
      sum = sum.add(mGraphs.a(r));
    }
    return sum.multiply(mConnected.a(mK));
  }
}
