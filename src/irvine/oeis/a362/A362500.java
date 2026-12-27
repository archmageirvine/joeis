package irvine.oeis.a362;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a364.A364039;

/**
 * A362500 Number of symmetric compositions of n where differences between adjacent parts are in {-1,1}.
 * @author Gregory Morse
 */
public class A362500 extends Sequence0 {

  private final A364039 mEnding = new A364039();
  private long mRead = 0;
  private int mN = -1;

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ONE;
    }
    final long rows = mN / 2L + 1;
    while (mRead < rows * (rows + 1) / 2) {
      mEnding.next();
      ++mRead;
    }
    Z sum = Z.ONE;
    // A nontrivial palindrome has a single center and two reversed halves.
    for (int k = 1; 2 * k < mN; ++k) {
      final int center = mN - 2 * k;
      sum = sum.add(mEnding.get(k, center - 1)).add(mEnding.get(k, center + 1));
    }
    return sum;
  }
}
