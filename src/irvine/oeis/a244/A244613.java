package irvine.oeis.a244;

import irvine.oeis.FiniteSequence;

/**
 * A244613 Least number k &gt; 0 such that 2^k ends in exactly n consecutive increasing digits.
 * @author Georg Fischer
 */
public class A244613 extends FiniteSequence {

  private static int[] firsts(final int base, final int step, final int limit) {
    final int[] first = new int[limit];
    int remaining = limit;
    long power = 1;
    boolean truncated = false;
    for (int k = 1; remaining > 0; ++k) {
      power *= base;
      if (power >= 10000000000L) {
        truncated = true;
        power %= 10000000000L;
      }
      long t = power;
      int run = 1;
      // After truncation, zeros on the left of the suffix are significant.
      while (run < limit && (t >= 10 || truncated) && t % 10 == (t / 10) % 10 + step) {
        ++run;
        t /= 10;
      }
      if (first[run - 1] == 0) {
        first[run - 1] = k;
        --remaining;
      }
    }
    return first;
  }

  protected A244613(final int base, final int step, final int limit) {
    super(1, FINITE, firsts(base, step, limit));
  }

  /** Construct the sequence. */
  public A244613() {
    // No seven-digit increasing suffix (including 0123456) is divisible by 2^7.
    this(2, 1, 6);
  }
}
