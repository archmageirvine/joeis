package irvine.oeis.a370;

import java.util.BitSet;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A370400 Lexicographically earliest sequence of distinct nonnegative terms such that the last digit of a(n) is present in a(n+1).
 * @author Gregory Morse
 */
public class A370400 extends Sequence1 {

  private final boolean mFirst;
  private final int[] mNext = new int[10];
  private final BitSet mUsed = new BitSet();
  private int mPrev = 0;

  protected A370400(final boolean first) {
    mFirst = first;
  }

  @Override
  public Z next() {
    final int d = mFirst ? Integer.toString(mPrev).charAt(0) - '0' : mPrev % 10;
    int k = mUsed.nextClearBit(mNext[d]);
    while (Integer.toString(k).indexOf('0' + d) < 0) {
      k = mUsed.nextClearBit(k + 1);
    }
    mNext[d] = k;
    mUsed.set(k);
    mPrev = k;
    return Z.valueOf(k);
  }

  /** Construct the sequence. */
  public A370400() {
    this(false);
  }
}
