package irvine.oeis.a403;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A403573 Nonnegative integers whose representation in the Dumont-Thomas numeration system of the substitution a -&gt; ac, b -&gt; d, c -&gt; ab, d -&gt; aad ends in 0.
 * @author Sean A. Irvine
 */
public class A403573 extends Sequence0 {

  private StringBuilder mWord = new StringBuilder("a");
  private int mPos = 0;
  private long mSum = 0;

  private void expand() {
    final StringBuilder v = new StringBuilder(3 * mWord.length());
    for (int i = 0; i < mWord.length(); ++i) {
      switch (mWord.charAt(i)) {
        case 'a':
          v.append("ac");
          break;
        case 'b':
          v.append('d');
          break;
        case 'c':
          v.append("ab");
          break;
        case 'd':
          v.append("aad");
          break;
        default:
          throw new IllegalStateException();
      }
    }
    mWord = v;
  }

  @Override
  public Z next() {
    if (mPos >= mWord.length()) {
      expand();
    }
    final char c = mWord.charAt(mPos++);
    final long result = mSum;
    switch (c) {
      case 'a':
      case 'c':
        mSum += 2;
        break;
      case 'b':
        ++mSum;
        break;
      case 'd':
        mSum += 3;
        break;
      default:
        throw new IllegalStateException();
    }
    return Z.valueOf(result);
  }
}
