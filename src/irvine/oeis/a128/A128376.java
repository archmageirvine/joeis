package irvine.oeis.a128;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A128376 Palindromic primes with only composite digits (i.e.,4,6,8,9).
 * @author Gregory Morse
 */
public class A128376 extends Sequence1 {

  private final String mDigits;
  private int mLength = 1;
  private long mIndex = 0;
  private long mLimit;

  protected A128376(final String digits) {
    mDigits = digits;
    mLimit = digits.length();
  }

  /** Construct the sequence. */
  public A128376() {
    this("4689");
  }

  @Override
  public Z next() {
    while (true) {
      if (mIndex == mLimit) {
        ++mLength;
        mIndex = 0;
        if ((mLength & 1) != 0) {
          mLimit = Math.multiplyExact(mLimit, mDigits.length());
        }
      }
      // The only even-length palindromic prime is 11.
      if ((mLength & 1) == 0 && mLength > 2) {
        mIndex = mLimit;
        continue;
      }
      long k = mIndex++;
      final char[] s = new char[mLength];
      for (int j = (mLength - 1) / 2; j >= 0; --j) {
        s[j] = mDigits.charAt((int) (k % mDigits.length()));
        s[mLength - 1 - j] = s[j];
        k /= mDigits.length();
      }
      if (s[0] != '0') {
        final Z n = new Z(new String(s));
        if (n.isProbablePrime()) {
          return n;
        }
      }
    }
  }
}
