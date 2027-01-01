package irvine.oeis.a334;

import irvine.math.z.Z;
import irvine.oeis.recur.EarlierTermRecurrence;

/**
 * A334535 a(1) = 1, a(2) = 2, and for n &gt; 2, a(n) = 2*a(a(n-i))+a(n-1)-a(n-2) where i &gt;= 2 is the smallest number that satisfies a(n-i) &lt; n.
 * @author Gregory Morse
 */
public class A334535 extends EarlierTermRecurrence {

  /** Construct the sequence. */
  public A334535() {
    super(1, new long[] {1, 2}, (n, a) -> {
      long i = n - 2;
      while (a.apply(i).compareTo(Z.valueOf(n)) >= 0) {
        --i;
      }
      return a.apply(a.apply(i).longValueExact()).multiply2().add(a.apply(n - 1)).subtract(a.apply(n - 2));
    });
  }
}
