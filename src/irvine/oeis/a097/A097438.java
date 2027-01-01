package irvine.oeis.a097;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.recur.EarlierTermRecurrence;

/**
 * A097438 a(n) = Sum_{k|n} a(k) a(n-k) for n &gt;= 2, a(0)=0, a(1)=1.
 * @author Gregory Morse
 */
public class A097438 extends EarlierTermRecurrence {

  /** Construct the sequence. */
  public A097438() {
    super(0, new long[] {0, 1}, (n, a) -> {
      Z sum = Z.ZERO;
      for (final Z d : Jaguar.factor(n).divisors()) {
        final long k = d.longValue();
        if (k < n) {
          sum = sum.add(a.apply(k).multiply(a.apply(n - k)));
        }
      }
      return sum;
    });
  }
}
