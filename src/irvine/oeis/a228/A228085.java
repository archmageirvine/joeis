package irvine.oeis.a228;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A228085 a(n) = number of distinct k which satisfy n = k + wt(k), where wt(k) (A000120) gives the number of 1's in binary representation of a nonnegative integer k.
 * @author Gregory Morse
 */
public class A228085 extends Sequence0 {

  // k contributes at most 63 places ahead.
  private final int[] mCounts = new int[Long.SIZE];
  private long mN = 0;

  @Override
  public Z next() {
    ++mCounts[(int) ((mN + Long.bitCount(mN)) % Long.SIZE)];
    final int i = (int) (mN++ % Long.SIZE);
    final Z count = Z.valueOf(mCounts[i]);
    mCounts[i] = 0;
    return count;
  }
}
