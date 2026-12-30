package irvine.oeis.a105;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A105025 Write numbers in binary under each other; to get the next block of 2^k (k &gt;= 0) terms of the sequence, start at 2^k, read diagonals in downward direction and convert to decimal.
 * @author Gregory Morse
 */
public class A105025 extends LambdaSequence {

  /** Construct the sequence. */
  public A105025() {
    super(0, n -> {
      long res = 0;
      for (int k = Long.SIZE - 1 - Long.numberOfLeadingZeros(n), j = 0; k >= 0; --k, ++j) {
        res |= (n + j) & (1L << k);
      }
      return Z.valueOf(res);
    });
  }
}
