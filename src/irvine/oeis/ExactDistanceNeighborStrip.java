package irvine.oeis;

import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;

/**
 * Words in which every positive value has an equal neighbor at distance equal to that value.
 * The frontier remembers live left witnesses and forced future values.
 * @author Gregory Morse
 */
public class ExactDistanceNeighborStrip extends Sequence1 {

  private final int mMin;
  private final int mMax;
  private final int mBase;
  private final long[] mPowers;
  private final long mPlace;
  private Map<Long, Z> mCounts = Map.of(0L, Z.ONE);
  private final Map<Long, Long> mAged = new HashMap<>();

  /**
   * Construct the count of words over the interval from the minimum through the maximum.
   * @param min minimum value (zero or one)
   * @param max maximum value (one through nine)
   */
  public ExactDistanceNeighborStrip(final int min, final int max) {
    if (min < 0 || min > 1 || max < 1 || max > 9) {
      throw new IllegalArgumentException();
    }
    mMin = min;
    mMax = max;
    mBase = max + 1;
    mPowers = new long[max + 1];
    mPowers[0] = 1;
    for (int k = 1; k <= max; ++k) {
      mPowers[k] = mPowers[k - 1] * mBase;
    }
    mPlace = mPowers[max];
  }

  private int digit(final long word, final int index) {
    return (int) (word / mPowers[index] % mBase);
  }

  private long age(long previous) {
    long next = 0;
    for (int d = 1; d < mMax && previous != 0; ++d, previous /= mBase) {
      final long v = previous % mBase;
      if (v > d) {
        next += v * mPowers[d];
      }
    }
    return next;
  }

  @Override
  public Z next() {
    final Map<Long, Z> next = new HashMap<>();
    for (final Map.Entry<Long, Z> entry : mCounts.entrySet()) {
      final long key = entry.getKey();
      final long previous = key % mPlace;
      final long aged = mAged.computeIfAbsent(previous, this::age);
      final long obligations = key / mPlace;
      final int forced = (int) (obligations % mBase);
      final long remaining = obligations / mBase;
      for (int v = forced == 0 ? mMin : forced; v <= (forced == 0 ? mMax : forced); ++v) {
        long future = remaining;
        if (v != 0 && digit(previous, v - 1) != v) {
          // With no witness to the left, the only possible witness is v places to the right.
          final int pending = digit(future, v - 1);
          if (pending != 0 && pending != v) {
            continue;
          }
          if (pending == 0) {
            future += v * mPowers[v - 1];
          }
        }
        next.merge(future * mPlace + aged + v, entry.getValue(), Z::add);
      }
    }
    mCounts = next;
    Z total = Z.ZERO;
    for (final Map.Entry<Long, Z> entry : next.entrySet()) {
      if (entry.getKey() < mPlace) {
        total = total.add(entry.getValue());
      }
    }
    return total;
  }
}
