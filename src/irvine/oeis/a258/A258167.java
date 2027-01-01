package irvine.oeis.a258;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a001.A001113;

/**
 * A258167 Indices of the start of 9 successive distinct digits in the decimal expansion of e (2.718281828...).
 * @author Gregory Morse
 */
public class A258167 extends Sequence1 {

  private final A001113 mE = new A001113();
  private final long[] mLast = new long[10];
  private long mN;
  private long mStart = 1;

  @Override
  public Z next() {
    while (true) {
      final int digit = mE.next().intValue();
      mStart = Math.max(mStart, mLast[digit] + 1);
      mLast[digit] = ++mN;
      if (mN - mStart >= 8) {
        return Z.valueOf(mN - 8);
      }
    }
  }
}
