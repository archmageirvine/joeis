package irvine.oeis.a230;

import irvine.math.z.Z;
import irvine.oeis.a003.A003418;
import irvine.oeis.recur.EarlierTermRecurrence;
import java.util.function.LongFunction;

/**
 * A230714 a(n) = lcm(1,2,...,n)*a(floor(n/2))^2 for n &gt; 0, a(0) = 1.
 * @author Gregory Morse
 */
public class A230714 extends EarlierTermRecurrence {

  private static Z term(final long n, final LongFunction<Z> a) {
    return new A003418().a(n).multiply(a.apply(n / 2).square());
  }

  /** Construct the sequence. */
  public A230714() {
    super(0, new long[] {1}, A230714::term);
  }
}
