package irvine.oeis.a368;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A368844 a(n) gives the number of triples of equally spaced 0's in the binary expansion of n (without leading zeros).
 * @author Gregory Morse
 */
public class A368844 extends LambdaSequence {

  /** Construct the sequence. */
  public A368844() {
    super(0, A368844::compute);
  }

  private static Z compute(final long n) {
    final String word = Long.toBinaryString(n);
    int count = 0;
    for (int d = 1; d < word.length(); ++d) {
      for (int i = 0; i + 2 * d < word.length(); ++i) {
        final char bit = word.charAt(i);
        if (bit == '0' && word.charAt(i + d) == bit && word.charAt(i + 2 * d) == bit) {
          ++count;
        }
      }
    }
    return Z.valueOf(count);
  }
}
