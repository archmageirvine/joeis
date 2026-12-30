package irvine.oeis.a376;

import irvine.oeis.FilterNumberSequence;

/**
 * A376423 Nonnegative numbers m such that the run lengths in binary expansion of m, say (r_1, ..., r_k), correspond to a complete ruler: the sums r_i + ... r_j with i &lt;= j &lt;= k cover an initial interval of the positive integers.
 * @author Gregory Morse
 */
public class A376423 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A376423() {
    super(1, 0, n -> {
      final int bits = Long.SIZE - Long.numberOfLeadingZeros(n);
      final long marks = (n ^ (n >>> 1)) << 1 | 1;
      for (int i = 1; i < bits; ++i) {
        if ((marks & (marks >>> i)) == 0) {
          return false;
        }
      }
      return true;
    });
  }
}
