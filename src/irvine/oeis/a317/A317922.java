package irvine.oeis.a317;

import irvine.math.z.Z;
import irvine.oeis.recur.EarlierTermRecurrence;

/**
 * A317922 a(n) = number of k with 0 &lt; 2*k &lt; n-1 such that a(n-k) AND a(n-2*k) = a(n-k) (where AND denotes the bitwise AND operator).
 * @author Gregory Morse
 */
public class A317922 extends EarlierTermRecurrence {

  /** Construct the sequence. */
  public A317922() {
    super(1, new long[] {0}, (n, a) -> {
      // The attached program takes n - 2*k > 0, including k = (n-1)/2 for odd n.
      long count = 0;
      for (long k = 1; 2 * k < n; ++k) {
        final long x = a.apply(n - k).longValue();
        if ((x & a.apply(n - 2 * k).longValue()) == x) {
          ++count;
        }
      }
      return Z.valueOf(count);
    });
  }
}
