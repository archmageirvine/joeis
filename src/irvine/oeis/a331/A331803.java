package irvine.oeis.a331;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.base.BinarySubstrings;

/**
 * A331803 a(n) is the largest positive integer occurring, when written in binary, as a substring in both binary n and binary n+1.
 * @author Gregory Morse
 */
public class A331803 extends Sequence0 {

  private long mN = -1;

  @Override
  public Z next() {
    final String word = Long.toBinaryString(++mN);
    return Z.valueOf(BinarySubstrings.largestCommon(word, Long.toBinaryString(mN + 1)));
  }
}
