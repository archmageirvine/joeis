package irvine.oeis.a014;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A014886 n is equal to the number of 2's in all numbers &lt;= n written in base 8.
 * @author Sean A. Irvine, Gregory Morse
 */
public class A014886 extends FiniteSequence {

  // Count occurrences of a nonzero digit through n, place by place.
  private static long count(final long n, final int base, final int digit) {
    long sum = 0;
    for (long place = 1; place <= n; place *= base) {
      final long q = n / place;
      sum += q / base * place;
      if (q % base == digit) {
        sum += n % place + 1;
      } else if (q % base > digit) {
        sum += place;
      }
    }
    return sum;
  }

  private void search(final int base, final int digit, final long lo, final long hi) {
    // By monotonicity any fixed point must lie in both intervals.
    final long left = Math.max(lo, count(lo, base, digit));
    final long right = Math.min(hi, count(hi, base, digit));
    if (left == right) {
      if (count(left, base, digit) == left) {
        add(Z.valueOf(left));
      }
    } else if (left < right) {
      final long mid = (left + right) / 2;
      search(base, digit, left, mid);
      search(base, digit, mid + 1, right);
    }
  }

  protected A014886(final int base, final int digit) {
    this(base, digit, false);
  }

  protected A014886(final int base, final int digit, final boolean includeZero) {
    super(1, FINITE, new Z[0]);
    // Each block of B = base^(base+1) contributes B + B/base digits
    // in the low positions alone. After k >= base complete blocks
    // this already covers (k+1)B, ruling out all subsequent numbers.
    search(base, digit, includeZero ? 0 : 1, Z.valueOf(base).pow(base + 2).longValueExact() - 1);
  }

  /** Construct the sequence. */
  public A014886() {
    this(8, 2);
  }
}
