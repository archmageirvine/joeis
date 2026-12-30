package irvine.oeis.a068;

import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A068471 Number of n X n binary matrices with each 1 having at most 2 adjacent 1's.
 * @author Gregory Morse
 */
public class A068471 extends Sequence0 {

  private final int mMax;
  private int mN = -1;

  /**
   * Construct the sequence.
   * @param max maximum number of adjacent ones
   */
  protected A068471(final int max) {
    mMax = max;
  }

  /** Construct the sequence. */
  public A068471() {
    this(2);
  }

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ONE;
    }
    if (mN > 32) {
      throw new UnsupportedOperationException();
    }
    // Two bits per frontier cell: 0 empty, 1 open, 2 one neighbor left, 3 saturated.
    final long mask = (1L << (2 * mN - 2)) - 1;
    Map<Long, Z> counts = new HashMap<>();
    counts.put(0L, Z.ONE);
    for (int i = 0; i < mN * mN; ++i) {
      final Map<Long, Z> next = new HashMap<>();
      for (final Map.Entry<Long, Z> e : counts.entrySet()) {
        final long state = e.getKey();
        final int above = (int) (state >>> (2 * mN - 2));
        final int left = i % mN == 0 ? 0 : (int) (state & 3);
        final long rest = (state & mask) << 2;
        // Only the newest cell can have two unprocessed neighbors.
        next.merge(left == 2 ? rest - 4 : rest, e.getValue(), Z::add);
        if (above != 3 && left != 3) {
          final int degree = (above == 0 ? 0 : 1) + (left == 0 ? 0 : 1);
          final int code = Math.max(1, 3 - mMax + degree);
          next.merge((left == 2 ? rest + 4 : rest) | code, e.getValue(), Z::add);
        }
      }
      counts = next;
    }
    Z sum = Z.ZERO;
    for (final Z v : counts.values()) {
      sum = sum.add(v);
    }
    return sum;
  }
}
