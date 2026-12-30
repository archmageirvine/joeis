package irvine.oeis.a324;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence0;
import irvine.oeis.a002.A002872;

/**
 * A324014 Number of self-complementary set partitions of {1, ..., n} with no cyclical adjacencies (successive elements in the same block, where 1 is a successor of n).
 * @author Gregory Morse
 */
public class A324014 extends Sequence0 {

  private final Sequence mPairs = new A002872();
  private final List<Z> mCounts = new ArrayList<>();
  private Z mOdd = Z.ZERO;
  private int mN = -1;

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ONE;
    }
    if (mN == 1) {
      mCounts.add(mPairs.next());
      return Z.ZERO;
    }
    // Alois P. Heinz's binomial sums. Subtract the preceding odd
    // term to account for the cyclic boundary.
    final int n = mN / 2 - 1;
    final boolean odd = (mN & 1) != 0;
    Z sum = Z.ZERO;
    for (int k = 0; k <= n; ++k) {
      sum = sum.add(Binomial.binomial(n, k).multiply(mCounts.get(k)).shiftLeft(odd ? n - k : 0));
    }
    if (odd) {
      mCounts.add(mPairs.next());
      mOdd = sum.subtract(mOdd);
      return mOdd;
    }
    return sum.subtract(mOdd);
  }
}
