package irvine.oeis.a386;

import java.util.ArrayList;
import java.util.BitSet;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A386568 The number of binary self numbers not exceeding 10^n.
 * @author Gregory Morse
 */
public class A386568 extends Sequence0 {

  private final A386569 mCounts = new A386569();
  private final List<Z> mPowers = new ArrayList<>();
  private final List<Integer> mCorrections = new ArrayList<>();
  private final BitSet mGenerated = new BitSet();
  private Z mLimit = Z.ONE;

  private int correction(final int m, final int end) {
    int count = 0;
    for (int j = 0; j <= end; ++j) {
      if (!mGenerated.get(j) && mGenerated.get(m - 2 - j)) {
        ++count;
      }
    }
    return count;
  }

  @Override
  public Z next() {
    Z n = mLimit;
    mLimit = mLimit.multiply(10);
    while (mPowers.size() < n.bitLength()) {
      final int k = mPowers.size();
      mGenerated.set(k + Integer.bitCount(k));
      mPowers.add(mCounts.next());
      mCorrections.add(correction(k, k - 2));
    }
    Z sum = Z.ZERO;
    while (!n.isZero()) {
      final int m = n.bitLength() - 1;
      sum = sum.add(mPowers.get(m));
      n = n.clearBit(m);
      if (!n.isZero()) {
        // At 2^m+1+j, j and m-2-j must both have no generator.
        n = n.subtract(1);
        sum = sum.subtract(n.compareTo(m - 2) >= 0 ? mCorrections.get(m) : correction(m, n.intValueExact()));
      }
    }
    return sum;
  }
}
