package irvine.oeis.a128;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A128921 Palindromes m such that reverse of m^2 is also a square.
 * @author Gregory Morse
 */
public class A128921 extends Sequence1 {

  private static final boolean[] POSSIBLE = new boolean[10000];
  static {
    // Reversing the leading four digits must give a square modulo 10000.
    for (int k = 0; k < POSSIBLE.length; ++k) {
      final int r = k * k % POSSIBLE.length;
      POSSIBLE[1000 * (r % 10) + 100 * (r / 10 % 10) + 10 * (r / 100 % 10) + r / 1000] = true;
    }
  }

  private long mHalf = -1;
  private long mLimit = 10;
  private boolean mEven = false;

  private boolean possible() {
    if (mHalf < 1000 || mHalf >= 3037000499L) {
      return true;
    }
    // Before scaling by a power of ten, the palindrome lies in [h,h+1).
    long lo = mHalf * mHalf;
    long hi = (mHalf + 1) * (mHalf + 1);
    while (lo >= POSSIBLE.length) {
      lo /= 10;
      hi /= 10;
    }
    return hi != lo || POSSIBLE[(int) lo];
  }

  @Override
  public Z next() {
    while (true) {
      if (++mHalf == mLimit) {
        mEven = !mEven;
        if (mEven) {
          mHalf = mLimit / 10;
        } else {
          mLimit = Math.multiplyExact(mLimit, 10);
        }
      }
      if (possible()) {
        final String s = Long.toString(mHalf);
        final Z n = new Z(s + new StringBuilder(s.substring(0, mEven ? s.length() : s.length() - 1)).reverse());
        if (Functions.REVERSE.z(n.square()).isSquare()) {
          return n;
        }
      }
    }
  }
}
