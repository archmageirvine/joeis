package irvine.oeis.a192;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.recur.EarlierTermRecurrence;

/**
 * A192279 Anti-hypersigma(n): sum of the anti-divisors of n plus the recursive sum of the anti-divisors of the anti-divisors until 2 is reached.
 * @author Gregory Morse
 */
public class A192279 extends EarlierTermRecurrence {

  /** Construct the sequence. */
  public A192279() {
    super(3, new long[] {}, (n, earlier) -> {
      Z sum = Z.ZERO;
      for (int k = -1; k <= 1; ++k) {
        for (final Z d : Jaguar.factor(2 * n + k).divisors()) {
          final long v = d.longValue();
          if (v < n && n % v != 0) {
            sum = sum.add(d);
            if (v > 2) {
              sum = sum.add(earlier.apply(v));
            }
          }
        }
      }
      return sum;
    });
  }
}
