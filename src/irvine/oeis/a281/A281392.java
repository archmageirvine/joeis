package irvine.oeis.a281;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A281392 Number of occurrences of "01" as a subsequence in the binary expansion of n.
 * @author Gregory Morse
 */
public class A281392 extends Sequence0 {

  private long mN = -1;

  @Override
  public Z next() {
    final String word = Long.toBinaryString(++mN);
    long zeros = 1;
    long count = 0;
    for (int k = 0; k < word.length(); ++k) {
      if (word.charAt(k) == '0') {
        ++zeros;
      } else {
        count += zeros;
      }
    }
    return Z.valueOf(count);
  }
}
