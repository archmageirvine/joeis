package irvine.oeis.a306;

import irvine.math.z.Z;
import irvine.oeis.recur.EarlierTermRecurrence;
import java.util.function.LongFunction;

/**
 * A306777 a(0)=0, a(1)=1, a(n) = a(n-1) + sum(a(floor(n/d)), d=2^x, x=1...n).
 * @author Gregory Morse
 */
public class A306777 extends EarlierTermRecurrence {

  private static Z term(final long n, final LongFunction<Z> a) {
    Z sum = a.apply(n - 1);
    for (long k = n / 2; k > 0; k /= 2) {
      sum = sum.add(a.apply(k));
    }
    return sum;
  }

  /** Construct the sequence. */
  public A306777() {
    super(0, new long[] {0, 1}, A306777::term);
  }
}
