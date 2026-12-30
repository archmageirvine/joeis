package irvine.oeis.a215;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A215244 a(n) is the number of ways of writing the binary expansion of n as a product (or concatenation) of palindromes.
 * @author Gregory Morse
 */
public class A215244 extends LambdaSequence {

  /**
   * Construct the sequence.
   * @param palindrome whether the factors must be palindromes
   */
  protected A215244(final boolean palindrome) {
    super(0, n -> {
      final String s = Long.toBinaryString(n);
      final Z[] counts = new Z[s.length() + 1];
      counts[0] = Z.ONE;
      for (int i = 1; i <= s.length(); ++i) {
        Z sum = Z.ZERO;
        for (int j = 0; j < i; ++j) {
          final String part = s.substring(j, i);
          if (part.contentEquals(new StringBuilder(part).reverse()) == palindrome) {
            sum = sum.add(counts[j]);
          }
        }
        counts[i] = sum;
      }
      return counts[s.length()];
    });
  }

  /** Construct the sequence. */
  public A215244() {
    this(true);
  }
}
