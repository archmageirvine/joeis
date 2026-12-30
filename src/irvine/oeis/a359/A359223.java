package irvine.oeis.a359;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A359223 A "look-and-say" sequence. Describe the previous term by overstating the digit count by 1. a(1) = 1.
 * @author Gregory Morse
 */
public class A359223 extends Sequence1 {

  private String mTerm = "1";

  @Override
  public Z next() {
    final Z res = new Z(mTerm);
    final StringBuilder sb = new StringBuilder();
    int j = 0;
    while (j < mTerm.length()) {
      final int start = j;
      final char d = mTerm.charAt(j++);
      while (j < mTerm.length() && mTerm.charAt(j) == d) {
        ++j;
      }
      sb.append(j - start + 1).append(d);
    }
    mTerm = sb.toString();
    return res;
  }
}
