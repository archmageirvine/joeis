package irvine.oeis.a308;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.util.array.LongDynamicBooleanArray;

/**
 * A308419 Stopping time for Recam\u00e1n-like iteration of each n: a(0) = n, a(k) = a(k-1) - k if positive and not already in the sequence, a(k) = a(k-1) + k if not already in the sequence, otherwise stop.
 * @author Gregory Morse
 */
public class A308419 extends Sequence0 {

  private long mN = -1;

  @Override
  public Z next() {
    final LongDynamicBooleanArray seen = new LongDynamicBooleanArray();
    long x = ++mN;
    seen.set(x);
    for (long k = 1; ; ++k) {
      if (x > k && !seen.isSet(x - k)) {
        x -= k;
      } else {
        x += k;
        if (seen.isSet(x)) {
          return Z.valueOf(k);
        }
      }
      seen.set(x);
    }
  }
}
