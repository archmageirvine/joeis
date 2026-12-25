package irvine.oeis.a333;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A333124 a(n) is the number of square-subwords in the binary representation of n.
 * @author Gregory Morse
 */
public class A333124 extends LambdaSequence {

  /** Construct the sequence. */
  public A333124() {
    super(0, A333124::compute);
  }

  private static Z compute(final long n) {
    final String word = Long.toBinaryString(n);
    long count = 0;
    for (int k = 1; k <= word.length() / 2; ++k) {
      for (int j = 0; j + 2 * k <= word.length(); ++j) {
        if (word.regionMatches(j, word, j + k, k)) {
          ++count;
        }
      }
    }
    return Z.valueOf(count);
  }
}
