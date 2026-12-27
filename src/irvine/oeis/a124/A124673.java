package irvine.oeis.a124;

import java.util.function.LongPredicate;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A124673 Numbers with distinct prime digits.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A124673 extends FiniteSequence {

  private void append(final long n, final int digits, final int left, final LongPredicate test) {
    if (left == 0) {
      if (test.test(n)) {
        add(Z.valueOf(n));
      }
    } else {
      for (int mask = digits; mask != 0; mask &= mask - 1) {
        append(10 * n + Integer.numberOfTrailingZeros(mask), digits ^ Integer.lowestOneBit(mask), left - 1, test);
      }
    }
  }

  protected A124673(final int digits, final LongPredicate test) {
    super(1, FINITE, new Z[0]);
    for (int len = 1; len <= Integer.bitCount(digits); ++len) {
      append(0, digits, len, test);
    }
  }

  /** Construct the sequence. */
  public A124673() {
    this(0b10101100, n -> true);
  }
}
