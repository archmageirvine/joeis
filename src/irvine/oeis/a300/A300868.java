package irvine.oeis.a300;

import java.util.BitSet;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A300868 Lexicographically earliest sequence of distinct positive terms such that, for any n &gt; 0, n * a(n) is a Fibbinary number (A003714).
 * @author Gregory Morse
 */
public class A300868 extends Sequence1 {

  private final BitSet mUsed = new BitSet();
  private int mN = 0;
  private long mPrevious = 0;
  private long mPenultimate = 0;

  /**
   * Value required to be fibbinary.
   * @param n index
   * @param a penultimate term, or zero
   * @param b previous term, or zero
   * @param k candidate term
   * @return value to test
   */
  protected long value(final long n, final long a, final long b, final long k) {
    return n * k;
  }

  @Override
  public Z next() {
    mN = Math.incrementExact(mN);
    for (int k = mUsed.nextClearBit(1); ; k = mUsed.nextClearBit(Math.incrementExact(k))) {
      final long v = value(mN, mPenultimate, mPrevious, k);
      if ((v & (v >>> 1)) == 0) {
        mUsed.set(k);
        mPenultimate = mPrevious;
        mPrevious = k;
        return Z.valueOf(k);
      }
    }
  }
}
