package irvine.oeis.a022;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A022826 a(n) = a([ (n+1)/2 ]) + a([ (n+1)/3 ]) + . . . + a([ (n+1)/n ]).
 * @author Sean A. Irvine, Gregory Morse
 */
public class A022826 extends CachedSequence {

  protected A022826(final boolean shifted) {
    super(0, Long.class, (self, n) -> {
      if (n == 0) {
        return Z.ONE;
      }
      // The defining recurrence is indexed from 1, but the output starts at 0.
      final long m = n + 1;
      final long top = shifted ? m + 1 : m;
      Z sum = shifted ? Z.ZERO : Z.valueOf(-m / 2);
      for (long k = 2; k <= m; ) {
        final long q = top / k;
        final long end = Math.min(m, top / q);
        sum = sum.add(self.a(q - 1).multiply(end - k + 1));
        k = end + 1;
      }
      return sum;
    });
  }

  /** Construct the sequence. */
  public A022826() {
    this(true);
  }
}
