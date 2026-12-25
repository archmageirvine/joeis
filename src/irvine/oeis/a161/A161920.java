package irvine.oeis.a161;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A161920 a(n) = A161511(A004760(n)).
 * @author Gregory Morse
 */
public class A161920 extends LambdaSequence {
  /** Construct the sequence. */
  public A161920() {
    super(1, A161920::term);
  }

  private static Z term(final long n) {
    final long m = n - 1;
    final int bits = Long.SIZE - Long.numberOfLeadingZeros(m);
    int total = bits + 1;
    int rank = 0;
    for (int k = 0; k < bits; ++k) {
      if ((m & (1L << k)) != 0) {
        total += k - rank++;
      }
    }
    return Z.valueOf(total);
  }
}
