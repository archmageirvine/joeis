package irvine.oeis.a248;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A248392 "Look and say" sequence, but say everything mod 2; starting with 1.
 * @author Gregory Morse
 */
public class A248392 extends Sequence1 {

  private String mRow;
  private int mK = 0;

  protected A248392(final String seed) {
    mRow = seed;
  }

  /** Construct the sequence. */
  public A248392() {
    this("1");
  }

  @Override
  public Z next() {
    if (mK == mRow.length()) {
      final StringBuilder sb = new StringBuilder();
      int j = 0;
      while (j < mRow.length()) {
        final int start = j;
        final char d = mRow.charAt(j++);
        while (j < mRow.length() && mRow.charAt(j) == d) {
          ++j;
        }
        sb.append((j - start) & 1).append(d);
      }
      mRow = sb.toString();
      mK = 0;
    }
    return Z.valueOf(mRow.charAt(mK++) - '0');
  }
}
