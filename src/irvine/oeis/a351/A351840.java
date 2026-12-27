package irvine.oeis.a351;

import java.util.BitSet;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A351840 Lexicographically earliest infinite sequence of distinct positive integers such that a(1) = 1 and a(n-1) + a(n) is divisible by the first digit of a(n).
 * @author Gregory Morse
 */
public class A351840 extends Sequence1 {

  private final boolean mLast;
  private final BitSet mUsed = new BitSet();
  private int mLeast = 1;
  private long mPrev = 0;

  protected A351840(final boolean last) {
    mLast = last;
  }

  @Override
  public Z next() {
    for (int k = mLeast; ; k = mUsed.nextClearBit(k + 1)) {
      final int d = mLast ? k % 10 : Integer.toString(k).charAt(0) - '0';
      if (d != 0 && (mPrev + k) % d == 0) {
        mUsed.set(k);
        mLeast = mUsed.nextClearBit(mLeast);
        mPrev = k;
        return Z.valueOf(k);
      }
    }
  }

  /** Construct the sequence. */
  public A351840() {
    this(false);
  }
}
