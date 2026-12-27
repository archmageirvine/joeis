package irvine.oeis.a344;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A344474 Least number k such that half of the numbers from 0 to k inclusive contain the digit n.
 * @author Georg Fischer, Gregory Morse
 */
public class A344474 extends FiniteSequence {

  // Track the excess of numbers containing the digit over numbers avoiding it.
  private static long scan(final List<Z> hits, final int digit, final long start, final long size, final long avoiding, final long excess) {
    if (avoiding == 0) {
      if (excess < 0 && excess + size >= 0) {
        hits.add(Z.valueOf(start - excess - 1));
      }
    } else if (size == 1) {
      if (excess == 1) {
        hits.add(Z.valueOf(start));
      }
    } else if (excess <= avoiding && excess + size >= avoiding) {
      // Only subdivide a block if it is possible for the excess to reach zero.
      long balance = excess;
      for (int d = 0; d < 10; ++d) {
        balance = scan(hits, digit, start + d * (size / 10), size / 10, d == digit ? 0 : avoiding / 9, balance);
      }
      return balance;
    }
    return excess + size - 2 * avoiding;
  }

  static List<Z> halfNumbers(final int digit) {
    final List<Z> hits = new ArrayList<>();
    long excess = digit == 0 ? 1 : -1;
    long size = 1;
    long avoiding = 1;
    // Below 10^12 at most 1 + 9 + ... + 9^12 avoid the digit. The resulting excess
    // exceeds 9^12, the maximum loss in any subsequent block of length 10^12.
    for (int length = 1; length <= 12; ++length) {
      for (int d = 1; d < 10; ++d) {
        excess = scan(hits, digit, d * size, size, d == digit ? 0 : avoiding, excess);
      }
      size *= 10;
      avoiding *= 9;
    }
    return hits;
  }

  /** Construct the sequence. */
  public A344474() {
    super(0, FINITE, new Z[0]);
    for (int digit = 0; digit < 10; ++digit) {
      add(halfNumbers(digit).get(0));
    }
  }
}
