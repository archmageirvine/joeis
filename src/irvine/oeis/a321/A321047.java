package irvine.oeis.a321;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A321047 a(n) = Sum_{1&lt;=i&lt;j&lt;=n} floor(n*(1/i - 1/j)).
 * @author Gregory Morse
 */
public class A321047 extends LambdaSequence {

  /** Construct the sequence. */
  public A321047() {
    super(1, n -> count(Math.toIntExact(n)));
  }

  private static Z count(final int n) {
    final int[] remainder = new int[n + 1];
    final int[] order = new int[n];
    long whole = 0;
    for (int i = 1; i <= n; ++i) {
      order[i - 1] = i;
      remainder[i] = n % i;
      whole += (n / i) * (n + 1L - 2L * i);
    }
    // floor(x-y) is floor(x)-floor(y), minus one when frac(x)<frac(y).
    return Z.valueOf(whole - increasing(order, new int[n], remainder, 0, n));
  }

  private static long increasing(final int[] order, final int[] work, final int[] rem, final int lo, final int hi) {
    if (hi - lo < 2) {
      return 0;
    }
    final int mid = (lo + hi) / 2;
    long total = increasing(order, work, rem, lo, mid) + increasing(order, work, rem, mid, hi);
    int l = lo;
    int r = mid;
    for (int i = lo; i < hi; ++i) {
      if (r == hi || l < mid && (long) rem[order[l]] * order[r] >= (long) rem[order[r]] * order[l]) {
        work[i] = order[l++];
      } else {
        total += mid - l;
        work[i] = order[r++];
      }
    }
    System.arraycopy(work, lo, order, lo, hi - lo);
    return total;
  }
}
