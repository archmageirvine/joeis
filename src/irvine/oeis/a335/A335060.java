package irvine.oeis.a335;

import irvine.math.z.Z;
import irvine.oeis.recur.EarlierTermRecurrence;

/**
 * A335060 a(n) is the number of values of k &lt; n for which 4*(a(k) + a(n-k)) &lt; n.
 * @author Gregory Morse
 */
public class A335060 extends EarlierTermRecurrence {

  protected A335060(final boolean inclusive) {
    super(1, new long[] {0}, (n, a) -> {
      final long limit = (inclusive ? n : n - 1) / 4;
      long count = 0;
      for (long k = 1; 2 * k <= n; ++k) {
        if (a.apply(k).longValue() + a.apply(n - k).longValue() <= limit) {
          count += 2 * k == n ? 1 : 2;
        }
      }
      return Z.valueOf(count);
    });
  }

  /** Construct the sequence. */
  public A335060() {
    this(false);
  }
}
