package irvine.oeis.a343;

import java.util.BitSet;

import irvine.math.z.Z;
import irvine.oeis.recur.EarlierTermRecurrence;

/**
 * A343026 a(n) is the smallest positive integer such that there exists no positive integer k with 2k &lt; n where a(n-2k)*a(n-k)=a(n).
 * @author Gregory Morse
 */
public class A343026 extends EarlierTermRecurrence {

  /** Construct the sequence. */
  public A343026() {
    super(1, new long[] {1}, (n, a) -> {
      final BitSet seen = new BitSet();
      for (long k = 1; 2 * k < n; ++k) {
        final long v = a.apply(n - k).longValue() * a.apply(n - 2 * k).longValue();
        if (v <= n / 2) {
          seen.set((int) v);
        }
      }
      return Z.valueOf(seen.nextClearBit(1));
    });
  }
}
