package irvine.oeis.a321;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A321171 a(n) is the total number of 1's in binary that n shares with the positive integers less than n.
 * @author Gregory Morse
 */
public class A321171 extends LambdaSequence {

  /** Construct the sequence. */
  public A321171() {
    super(1, n -> {
      Z sum = Z.ZERO;
      for (long k = n; k != 0; k &= k - 1) {
        final long bit = Long.lowestOneBit(k);
        sum = sum.add(((n - n % bit - bit) / 2) + n % bit);
      }
      return sum;
    });
  }
}
