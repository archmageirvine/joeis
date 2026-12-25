package irvine.oeis.a089;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A089183 Palindromes in which, in the first half of the number, digits appear in the order 1, 0, 2, 3, 1, 0, 2, 3, 1, ...
 * @author Gregory Morse
 */
public class A089183 extends Sequence1 {

  private int mN = 0;

  @Override
  public Z next() {
    final int length = ++mN;
    final int h = (length + 1) / 2;
    final String half = "1023".repeat((h + 3) / 4).substring(0, h);
    return new Z(half + new StringBuilder(half.substring(0, length / 2)).reverse());
  }
}
