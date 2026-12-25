package irvine.oeis.a331;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.base.BinarySubstrings;

/**
 * A331804 a(n) is the largest positive integer occurring, when written in binary, as a substring in both binary n and its reversal (A030101(n)).
 * @author Gregory Morse
 */
public class A331804 extends Sequence0 {

  private long mN = -1;

  @Override
  public Z next() {
    final String word = Long.toBinaryString(++mN);
    return Z.valueOf(BinarySubstrings.largestCommon(word, new StringBuilder(word).reverse().toString()));
  }
}
