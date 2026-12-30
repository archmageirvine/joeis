package irvine.oeis.a372;

import java.util.ArrayList;
import java.util.BitSet;
import java.util.List;

import irvine.math.z.Z;
import irvine.math.z.Zeckendorf;
import irvine.oeis.Sequence0;

/**
 * A372654 Lexicographically earliest sequence of distinct nonnegative integers such that for any n &gt;= 0, the dual Zeckendorf representations of n and a(n) have no common missing Fibonacci number.
 * @author Gregory Morse
 */
public class A372654 extends Sequence0 {

  private final List<Long> mMasks = new ArrayList<>();
  private final BitSet mUsed = new BitSet();
  private int mN = -1;
  private int mLast;

  protected long mask(final int n) {
    final Z dual = Zeckendorf.dual(Z.valueOf(n));
    return Z.ONE.shiftLeft(dual.bitLength()).subtract(1).xor(dual).longValueExact();
  }

  private long cachedMask(final int n) {
    while (mMasks.size() <= n) {
      mMasks.add(mask(mMasks.size()));
    }
    return mMasks.get(n);
  }

  protected long forbidden(final int n, final int last) {
    return cachedMask(n);
  }

  @Override
  public Z next() {
    final long bits = forbidden(++mN, mLast);
    int k = mUsed.nextClearBit(0);
    while ((cachedMask(k) & bits) != 0) {
      k = mUsed.nextClearBit(k + 1);
    }
    mUsed.set(k);
    mLast = k;
    return Z.valueOf(k);
  }
}
