package irvine.oeis.a178;

import irvine.math.z.Z;
import irvine.oeis.recur.EarlierTermRecurrence;
import java.util.function.LongFunction;

/**
 * A178306 a(0)=0, a(1)=a(2)=1 and a(3*k) = a(k), a(3*k+1) = a(k)+a(k+1), a(3*k+2) = 2*a(k) for k &gt;= 1.
 * @author Gregory Morse
 */
public class A178306 extends EarlierTermRecurrence {

  private static Z step(final long n, final LongFunction<Z> a) {
    final Z v = a.apply(n / 3);
    if (n % 3 == 0) {
      return v;
    }
    return n % 3 == 1 ? v.add(a.apply(n / 3 + 1)) : v.multiply2();
  }

  /** Construct the sequence. */
  public A178306() {
    super(0, new long[] {0, 1, 1}, A178306::step);
  }
}
