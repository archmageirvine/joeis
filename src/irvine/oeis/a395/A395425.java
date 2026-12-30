package irvine.oeis.a395;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A395425 In the binary expansion of n without leading zeros, say (b_1, b_2, ..., b_w), reverse even-indexed bits.
 * @author Gregory Morse
 */
public class A395425 extends Sequence0 {

  private long mN = -1;

  @Override
  public Z next() {
    final long n = ++mN;
    final char[] s = Long.toBinaryString(n).toCharArray();
    for (int i = 1, j = (s.length & ~1) - 1; i < j; i += 2, j -= 2) {
      final char t = s[i];
      s[i] = s[j];
      s[j] = t;
    }
    return new Z(new String(s), 2);
  }
}
