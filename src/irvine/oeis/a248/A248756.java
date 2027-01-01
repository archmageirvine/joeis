package irvine.oeis.a248;

import irvine.math.z.Z;
import irvine.oeis.recur.EarlierTermRecurrence;

/**
 * A248756 a(n) = smallest k such that a(n-k) and n have the same number of 1's in their binary expansions, or a(n) = n if no such k exists.
 * @author Gregory Morse
 */
public class A248756 extends EarlierTermRecurrence {

  /** Construct the sequence. */
  public A248756() {
    super(1, new long[] {1}, (n, a) -> {
      final int weight = Long.bitCount(n);
      for (long k = 1; k < n; ++k) {
        if (a.apply(n - k).bitCount() == weight) {
          return Z.valueOf(k);
        }
      }
      return Z.valueOf(n);
    });
  }
}
