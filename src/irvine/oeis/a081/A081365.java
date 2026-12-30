package irvine.oeis.a081;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A081365 Numbers whose name in American English is a word-palindrome, reading the same forward and backward.
 * @author Gregory Morse
 */
public class A081365 extends Sequence1 {

  private Z mScale = Z.ONE;
  private int mK = 0;

  @Override
  public Z next() {
    // Each scale word can occur only once, so it must be the central word.
    if (++mK > (mScale.isOne() ? 9 : 180)) {
      mScale = mScale.multiply(1000);
      mK = 1;
    }
    if (mScale.isOne()) {
      return Z.valueOf(101L * mK);
    }
    if (mK < 100) {
      return mScale.multiply(mK).add(mK);
    }
    // The other reversible groups are "a hundred b" with a and b nonzero digits.
    final int a = (mK - 100) / 9 + 1;
    final int b = (mK - 100) % 9 + 1;
    return mScale.multiply(100L * a + b).add(100L * b + a);
  }
}
