package irvine.oeis.a317;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.recur.EarlierTermRecurrence;

/**
 * A317853 a(1) = 1; a(n &gt; 1) = Sum_{0 &lt; k &lt; n} (-1)^(n - k - 1) a(n - k) Sum_{d|k} a(d).
 * @author Gregory Morse
 */
public class A317853 extends EarlierTermRecurrence {

  /** Construct the sequence. */
  public A317853() {
    super(1, new long[] {1}, (n, a) -> {
      Z sum = Z.ZERO;
      for (long k = 1; k < n; ++k) {
        Z s = Z.ZERO;
        for (final Z d : Jaguar.factor(k).divisors()) {
          s = s.add(a.apply(d.longValue()));
        }
        final Z term = s.multiply(a.apply(n - k));
        sum = ((n - k) & 1) == 1 ? sum.add(term) : sum.subtract(term);
      }
      return sum;
    });
  }
}
