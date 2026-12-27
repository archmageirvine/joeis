package irvine.oeis.a336;

import java.util.BitSet;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A336193 Lexicographically earliest sequence of distinct positive integers such that for any n &gt; 0, n + a(n) can be computed without carry in base 10.
 * @author Gregory Morse
 */
public class A336193 extends AbstractSequence {

  private final int mBase;
  private final boolean mUseIndex;
  private final BitSet mUsed = new BitSet();
  private int mLeast;
  private int mN = 0;
  private int mPrev = 0;

  protected A336193(final int offset, final int base, final boolean useIndex) {
    super(offset);
    mBase = base;
    mUseIndex = useIndex;
    mLeast = offset;
  }

  private boolean carry(int a, int b) {
    while (a > 0 && b > 0) {
      if (a % mBase + b % mBase >= mBase) {
        return true;
      }
      a /= mBase;
      b /= mBase;
    }
    return false;
  }

  @Override
  public Z next() {
    final int t = mUseIndex ? ++mN : mPrev;
    int k = mLeast;
    while (carry(t, k)) {
      k = mUsed.nextClearBit(k + 1);
    }
    mUsed.set(k);
    mLeast = mUsed.nextClearBit(mLeast);
    mPrev = k;
    return Z.valueOf(k);
  }

  /** Construct the sequence. */
  public A336193() {
    this(1, 10, true);
  }
}
