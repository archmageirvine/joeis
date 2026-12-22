package irvine.oeis.a120;

import irvine.math.function.Functions;
import irvine.oeis.recur.EarlierTermRecurrence;

/**
 * A120245 a(1) = 1. a(m(m+1)/2 + k) = a(m) + a(k), 1 &lt;= k &lt;= m+1, m &gt;= 1.
 * @author Gregory Morse
 */
public class A120245 extends EarlierTermRecurrence {

  /** Construct the sequence. */
  public A120245() {
    super(1, new long[] {1}, (n,
            a) -> {
      final long m = Functions.TRINV.l(n - 1);
      final long k = n - Functions.TRIANGULAR.l(m);
      return a.apply(m).add(a.apply(k));
    });
  }
}
