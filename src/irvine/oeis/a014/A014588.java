package irvine.oeis.a014;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence0;
import irvine.util.array.DynamicByteArray;

/**
 * A014588 Nim function for Take-a-Fibonacci-Game (a subtraction game).
 * @author Sean A. Irvine
 */
public class A014588 extends Sequence0 implements DirectSequence {

  private final DynamicByteArray mGrundy = new DynamicByteArray();
  private long mN = -1;

  @Override
  public Z a(final long n) {
    final int limit = Math.toIntExact(n);
    if (limit == Integer.MAX_VALUE) {
      throw new UnsupportedOperationException();
    }
    for (int k = mGrundy.length(); k <= limit; ++k) {
      // Fewer than 46 distinct positive Fibonacci moves fit in an int.
      long seen = 0;
      long prev = 1;
      for (long f = 1; f <= k; ) {
        seen |= 1L << mGrundy.get(k - (int) f);
        final long next = prev + f;
        prev = f;
        f = next;
      }
      mGrundy.set(k, (byte) Long.numberOfTrailingZeros(~seen));
    }
    return Z.valueOf(mGrundy.get(limit));
  }

  @Override
  public Z a(final Z n) {
    return a(n.intValueExact());
  }

  @Override
  public Z next() {
    return a(++mN);
  }
}
