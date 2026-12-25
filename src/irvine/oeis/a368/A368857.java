package irvine.oeis.a368;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A368857 a(n) gives the maximum number of equally spaced equal digits in the binary expansion of n (without leading zeros).
 * @author Gregory Morse
 */
public class A368857 extends LambdaSequence {

  /** Construct the sequence. */
  public A368857() {
    super(0, A368857::compute);
  }

  private static Z compute(final long n) {
    final String word = Long.toBinaryString(n);
    int count = n == 0 ? 0 : 1;
    for (int d = 1; d < word.length(); ++d) {
      for (int i = 0; i + d < word.length(); ++i) {
        final char bit = word.charAt(i);
        int length = 1;
        for (int k = i + d; k < word.length() && word.charAt(k) == bit; k += d) {
          ++length;
        }
        count = Math.max(count, length);
      }
    }
    return Z.valueOf(count);
  }
}
