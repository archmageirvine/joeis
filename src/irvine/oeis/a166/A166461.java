package irvine.oeis.a166;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A166461 a(n) is the smallest integer &gt; a(n-1) such that a(n) shares no digit with a(n-1) and c=a(n-1)+a(n), and also a(n-1) shares no digit with c.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A166461 extends FiniteSequence {

  // Construct x and x + sum from right to left, then check the final carry.
  private static long search(final long min, final long sum, final long x, final long place, final int left, final int forbidden, final int digits, final int total) {
    if (left == 0) {
      return x > min && (sum == 0 || (Functions.SYNDROME.i(sum) & (forbidden | digits)) == 0) ? x : Long.MAX_VALUE;
    }
    long best = Long.MAX_VALUE;
    for (int d = left == 1 ? 1 : 0; d < 10; ++d) {
      final int a = 1 << d;
      final int b = 1 << (int) ((sum + d) % 10);
      if ((a & (forbidden | total | b)) == 0 && (b & (forbidden | digits)) == 0) {
        best = Math.min(best, search(min, (sum + d) / 10, x + d * place, place * 10, left - 1, forbidden, digits | a, total | b));
      }
    }
    return best;
  }

  private static long nextTerm(final long prev, final long last) {
    final int forbidden = Functions.SYNDROME.i(last) | (prev == 0 ? 0 : Functions.SYNDROME.i(prev));
    final long sum = prev + last;
    // Above the digits of sum, each nonleading column must propagate a
    // carry (9 + 1 = 10) to avoid equal digits. Such columns can be deleted.
    for (int length = Long.toString(last).length(); length <= Long.toString(sum).length() + 1; ++length) {
      final long t = search(last, sum, 0, 1, length, forbidden, 0, 0);
      if (t != Long.MAX_VALUE) {
        return t;
      }
    }
    return Long.MAX_VALUE;
  }

  protected A166461(final long seed, final boolean two) {
    super(1, FINITE, new Z[0]);
    long prev = two ? 1 : 0;
    if (two) {
      add(Z.ONE);
    }
    long last = seed;
    while (last != Long.MAX_VALUE) {
      add(Z.valueOf(last));
      final long t = nextTerm(prev, last);
      if (two) {
        prev = last;
      }
      last = t;
    }
  }

  /** Construct the sequence. */
  public A166461() {
    this(1, false);
  }
}
