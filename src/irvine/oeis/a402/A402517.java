package irvine.oeis.a402;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A402517 Sprague-Grundy value of the position consisting of one heap of k stones for each k such that the k-th binary digit of n from the right is 1, in the game where a move splits a heap into two unequal positive heaps whose sizes are not currently present.
 * @author Sean A. Irvine
 */
public class A402517 extends Sequence0 {

  private final List<Split> mSplits = new ArrayList<>();
  private final List<Integer> mA = new ArrayList<>();
  private int mNextK = 3;

  private static class Split {
    final Z mBit;
    final Z mPair;

    Split(final int k, final int i) {
      mBit = Z.ONE.shiftLeft(k - 1);
      mPair = Z.ONE.shiftLeft(i - 1).add(Z.ONE.shiftLeft(k - i - 1));
    }
  }

  private void extendSplits(final int n) {
    final int bits = Functions.DIGIT_LENGTH.i(2, n);
    while (mNextK <= bits) {
      final int k = mNextK++;
      for (int i = 1; i < (k + 1) / 2; ++i) {
        mSplits.add(new Split(k, i));
      }
    }
  }

  @Override
  public Z next() {
    final int n = mA.size();
    extendSplits(n);
    final Set<Integer> seen = new HashSet<>();
    final Z nn = Z.valueOf(n);
    for (final Split split : mSplits) {
      if (nn.and(split.mBit).isZero() || !nn.and(split.mPair).isZero()) {
        continue;
      }
      final Z index = nn.xor(split.mBit).or(split.mPair);
      final int j = index.intValue();
      if (j >= 0 && j < mA.size()) {
        seen.add(mA.get(j));
      }
    }
    int g = 0;
    while (seen.contains(g)) {
      ++g;
    }
    mA.add(g);
    return Z.valueOf(g);
  }
}
