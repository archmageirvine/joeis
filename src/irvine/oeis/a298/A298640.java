package irvine.oeis.a298;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.memory.MemorySequence;

/**
 * A298640 Number of compositions (ordered partitions) of n^2 into squares &gt; 1.
 * @author Gregory Morse
 */
public class A298640 extends Sequence0 {

  private int mN = -1;
  private final MemorySequence mCompositions = new MemorySequence(0, 1) {
    @Override
    protected Z computeNext() {
      Z sum = Z.ZERO;
      final int n = size();
      for (int k = 2; k <= n / k; ++k) {
        sum = sum.add(a(n - k * k));
      }
      return sum;
    }
  };

  @Override
  public Z next() {
    return mCompositions.a(Math.multiplyExact(++mN, mN));
  }
}
