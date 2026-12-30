package irvine.oeis.a087;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A087888 Given a sequence u consisting just of 1's and 2's, let f(u)(n) be the length of n-th run. Then we may define a sequence u = {a(n)} by a(n)=f^(n-1)(u)(1) (starting with n=1).
 * @author Gregory Morse
 */
public class A087888 extends Sequence1 {

  private String mWord;
  private int mDepth;
  private int mPos = 0;

  protected A087888(final String prefix) {
    mWord = prefix;
    mDepth = prefix.length() - 1;
  }

  /** Construct the sequence. */
  public A087888() {
    this("2122112");
  }

  // The first letter of each successive run-length sequence is known
  // from the prefix. Invert one more level, alternating 1 and 2.
  private void extend() {
    String s = mWord.substring(mDepth, mDepth + 1);
    for (int k = mDepth - 1; k >= 0; --k) {
      final StringBuilder sb = new StringBuilder();
      char c = mWord.charAt(k);
      for (int j = 0; j < s.length(); ++j) {
        sb.append(c);
        if (s.charAt(j) == '2') {
          sb.append(c);
        }
        c = c == '1' ? '2' : '1';
      }
      s = sb.toString();
    }
    ++mDepth;
    mWord = s;
  }

  @Override
  public Z next() {
    while (mPos == mWord.length()) {
      extend();
    }
    return Z.valueOf(mWord.charAt(mPos++) - '0');
  }
}
