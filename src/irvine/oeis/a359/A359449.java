package irvine.oeis.a359;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A359449 Positive integers in which the sum of the k-th powers of their digits is a prime number for k = 1, 2, 3, 4, 5, and 6 but not for k=7.
 * @author Gregory Morse
 */
public class A359449 extends FilterSequence {

  /** Construct the sequence. */
  public A359449() {
    super(1, new A000027(), n -> {
      final int[] digits = n.toString().chars().map(c -> c - '0').toArray();
      for (int k = 1; k <= 7; ++k) {
        Z sum = Z.ZERO;
        for (final int d : digits) {
          sum = sum.add(Z.valueOf(d).pow(k));
        }
        if (sum.isProbablePrime() == (k == 7)) {
          return false;
        }
      }
      return true;
    });
  }
}
