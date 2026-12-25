package irvine.oeis.a107;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A107345 From the binary representation of n: binomial(number of zeros, number of blocks of contiguous zeros).
 * @author Gregory Morse
 */
public class A107345 extends LambdaSequence {

  /** Construct the sequence. */
  public A107345() {
    super(0, A107345::compute);
  }

  private static Z compute(final long n) {
    final String word = Long.toBinaryString(n);
    int zeros = 0;
    int groups = 0;
    for (int k = 0; k < word.length(); ++k) {
      if (word.charAt(k) == '0') {
        ++zeros;
        if (k == 0 || word.charAt(k - 1) == '1') {
          ++groups;
        }
      }
    }
    return Binomial.binomial(zeros, groups);
  }
}
