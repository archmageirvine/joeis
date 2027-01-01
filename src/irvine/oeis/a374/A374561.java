package irvine.oeis.a374;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A374561 Integers which are palindromes when expressed in more than one base 2 to 10.
 * @author Gregory Morse
 */
public class A374561 extends Sequence1 {

  private final long[] mPrefix = new long[11];
  private final long[] mLimit = new long[11];
  private final long[] mNext = new long[11];
  private final boolean[] mEven = new boolean[11];

  /** Construct the sequence. */
  public A374561() {
    for (int base = 2; base <= 10; ++base) {
      mLimit[base] = base;
      advance(base);
    }
  }

  private void advance(final int base) {
    if (++mPrefix[base] == mLimit[base]) {
      mEven[base] = !mEven[base];
      if (mEven[base]) {
        mPrefix[base] /= base;
      } else {
        mLimit[base] *= base;
      }
    }
    long n = mPrefix[base];
    for (long k = mEven[base] ? n : n / base; k != 0; k /= base) {
      n = Math.addExact(Math.multiplyExact(n, base), k % base);
    }
    mNext[base] = n;
  }

  @Override
  public Z next() {
    while (true) {
      long min = mNext[2];
      for (int base = 3; base <= 10; ++base) {
        min = Math.min(min, mNext[base]);
      }
      int count = 0;
      for (int base = 2; base <= 10; ++base) {
        if (mNext[base] == min) {
          advance(base);
          ++count;
        }
      }
      if (count > 1) {
        return Z.valueOf(min);
      }
    }
  }
}
