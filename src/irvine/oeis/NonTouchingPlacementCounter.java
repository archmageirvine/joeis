package irvine.oeis;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import irvine.math.z.Z;

/**
 * Counts selections of mutually non-touching placements in a fixed cell order.
 * @author Gregory Morse
 */
final class NonTouchingPlacementCounter {

  private static final class Placement {
    private final Z mFootprint;
    private final Z mHalo;

    private Placement(final Z footprint, final Z halo) {
      mFootprint = footprint;
      mHalo = halo;
    }
  }

  private static final class Step {
    private final List<Placement> mPlacements;
    private final int mShift;
    private final Z mUsable;

    private Step(final List<Placement> placements, final int shift, final Z usable) {
      mPlacements = placements;
      mShift = shift;
      mUsable = usable;
    }
  }

  private static final class WordWeights {
    private long[] mKeys = new long[16];
    private long[] mCounts = new long[mKeys.length];
    private final Map<Long, Z> mLarge = new HashMap<>();
    private int mSize;

    private static int slot(final long key, final long[] keys, final long[] counts) {
      long h = key ^ (key >>> 33);
      h *= 0xff51afd7ed558ccdL;
      h ^= h >>> 33;
      h *= 0xc4ceb9fe1a85ec53L;
      final int mask = keys.length - 1;
      int p = (int) (h ^ (h >>> 33)) & mask;
      while (counts[p] != 0 && keys[p] != key) {
        p = (p + 1) & mask;
      }
      return p;
    }

    private void grow() {
      final long[] keys = new long[Math.multiplyExact(2, mKeys.length)];
      final long[] counts = new long[keys.length];
      for (int k = 0; k < mKeys.length; ++k) {
        if (mCounts[k] != 0) {
          final int p = slot(mKeys[k], keys, counts);
          keys[p] = mKeys[k];
          counts[p] = mCounts[k];
        }
      }
      mKeys = keys;
      mCounts = counts;
    }

    private void clear() {
      Arrays.fill(mCounts, 0);
      mLarge.clear();
      mSize = 0;
    }

    private void add(final long key, final long count, final Z large) {
      final int p = slot(key, mKeys, mCounts);
      final long old = mCounts[p];
      if (old == 0) {
        mKeys[p] = key;
        ++mSize;
      }
      if (count > 0 && old >= 0 && old <= Long.MAX_VALUE - count) {
        mCounts[p] = old + count;
      } else {
        // A negative slot is a marker, never a count.
        final Z lhs = old < 0 ? mLarge.get(key) : Z.valueOf(old);
        mLarge.put(key, lhs.add(count < 0 ? large : Z.valueOf(count)));
        mCounts[p] = -1;
      }
      if (mSize >= mKeys.length - mKeys.length / 3) {
        grow();
      }
    }

    private Z zeroWeight() {
      final long count = mCounts[slot(0, mKeys, mCounts)];
      return count < 0 ? mLarge.get(0L) : Z.valueOf(count);
    }
  }

  private static final class DoubleWordWeights {
    private long[] mKeys = new long[16];
    private long[] mUpper = new long[mKeys.length];
    private long[] mCounts = new long[mKeys.length];
    private Z[] mLarge;
    private int mSize;

    private static int slot(final long key, final long upper, final long[] keys, final long[] high, final long[] counts) {
      long h = key ^ Long.rotateLeft(upper, 19);
      h ^= h >>> 33;
      h *= 0xff51afd7ed558ccdL;
      h ^= h >>> 33;
      h *= 0xc4ceb9fe1a85ec53L;
      final int mask = keys.length - 1;
      int p = (int) (h ^ (h >>> 33)) & mask;
      while (counts[p] != 0 && (keys[p] != key || high[p] != upper)) {
        p = (p + 1) & mask;
      }
      return p;
    }

    private long upper(final int p) {
      return mUpper[p];
    }

    private void grow() {
      final long[] keys = new long[Math.multiplyExact(2, mKeys.length)];
      final long[] high = new long[keys.length];
      final long[] counts = new long[keys.length];
      final Z[] large = mLarge == null ? null : new Z[keys.length];
      for (int k = 0; k < mKeys.length; ++k) {
        final long weight = mCounts[k];
        if (weight != 0) {
          final long upper = upper(k);
          final int p = slot(mKeys[k], upper, keys, high, counts);
          keys[p] = mKeys[k];
          counts[p] = weight;
          high[p] = upper;
          if (weight < 0) {
            large[p] = mLarge[k];
          }
        }
      }
      mKeys = keys;
      mUpper = high;
      mCounts = counts;
      mLarge = large;
    }

    private void clear() {
      Arrays.fill(mCounts, 0);
      if (mLarge != null) {
        Arrays.fill(mLarge, null);
      }
      mSize = 0;
    }

    private void add(final long key, final long upper, final long count, final Z large) {
      final int p = slot(key, upper, mKeys, mUpper, mCounts);
      final long old = mCounts[p];
      if (old == 0) {
        mKeys[p] = key;
        mUpper[p] = upper;
        ++mSize;
      }
      if (count > 0 && old >= 0 && old <= Long.MAX_VALUE - count) {
        mCounts[p] = old + count;
      } else {
        if (mLarge == null) {
          mLarge = new Z[mKeys.length];
        }
        final Z lhs = old < 0 ? mLarge[p] : Z.valueOf(old);
        mLarge[p] = lhs.add(count < 0 ? large : Z.valueOf(count));
        mCounts[p] = -1;
      }
      if (mSize >= mKeys.length - mKeys.length / 3) {
        grow();
      }
    }

    private Z zeroWeight() {
      final int p = slot(0, 0, mKeys, mUpper, mCounts);
      final long count = mCounts[p];
      return count < 0 ? mLarge[p] : Z.valueOf(count);
    }
  }

  private final TreeMap<Integer, List<Placement>> mAnchors = new TreeMap<>();

  // The footprint contains the anchor at bit zero. Halo and footprint use the
  // same cell order, with all cells earlier than the anchor omitted.
  void add(final int anchor, final Z footprint, final Z halo) {
    mAnchors.computeIfAbsent(anchor, k -> new ArrayList<>()).add(new Placement(footprint, halo));
  }

  private static List<Step> steps(final TreeMap<Integer, List<Placement>> anchors) {
    final List<Step> steps = new ArrayList<>();
    Z usable = Z.ZERO;
    int next = anchors.isEmpty() ? 0 : anchors.lastKey() + 1;
    for (final Map.Entry<Integer, List<Placement>> kv : anchors.descendingMap().entrySet()) {
      final int shift = next - kv.getKey();
      steps.add(new Step(kv.getValue(), shift, usable));
      usable = usable.shiftLeft(shift);
      for (final Placement p : kv.getValue()) {
        usable = usable.or(p.mFootprint);
      }
      next = kv.getKey();
    }
    Collections.reverse(steps);
    return steps;
  }

  private static long advance(final long blocked, final int shift, final long usable) {
    return shift >= Long.SIZE ? 0 : (blocked >>> shift) & usable;
  }

  private static Z countWords(final List<Step> steps) {
    WordWeights counts = new WordWeights();
    WordWeights next = new WordWeights();
    counts.add(0, 1, null);
    for (final Step step : steps) {
      next.clear();
      final int length = step.mPlacements.size();
      final long[] footprints = new long[length];
      final long[] halos = new long[length];
      for (int k = 0; k < length; ++k) {
        final Placement p = step.mPlacements.get(k);
        footprints[k] = p.mFootprint.longValue();
        halos[k] = p.mHalo.longValue();
      }
      final long usable = step.mUsable.longValue();
      for (int j = 0; j < counts.mKeys.length; ++j) {
        final long weight = counts.mCounts[j];
        if (weight != 0) {
          final long blocked = counts.mKeys[j];
          final Z large = weight < 0 ? counts.mLarge.get(blocked) : null;
          next.add(advance(blocked, step.mShift, usable), weight, large);
          if ((blocked & 1) == 0) {
            for (int k = 0; k < length; ++k) {
              if ((blocked & footprints[k]) == 0) {
                next.add(advance(blocked | halos[k], step.mShift, usable), weight, large);
              }
            }
          }
        }
      }
      final WordWeights old = counts;
      counts = next;
      next = old;
    }
    return counts.zeroWeight();
  }

  private static long advance(final long blocked, final long upper, final int shift, final long usable) {
    if (shift >= 2 * Long.SIZE) {
      return 0;
    }
    if (shift >= Long.SIZE) {
      return (upper >>> (shift - Long.SIZE)) & usable;
    }
    return ((blocked >>> shift) | (shift == 0 ? 0 : upper << (Long.SIZE - shift))) & usable;
  }

  private static long advanceUpper(final long upper, final int shift, final long usable) {
    return shift >= Long.SIZE ? 0 : (upper >>> shift) & usable;
  }

  private static Z countDoubleWords(final List<Step> steps) {
    DoubleWordWeights counts = new DoubleWordWeights();
    DoubleWordWeights next = new DoubleWordWeights();
    counts.add(0, 0, 1, null);
    for (final Step step : steps) {
      next.clear();
      final int length = step.mPlacements.size();
      final long[] footprints = new long[length];
      final long[] footprintsHigh = new long[length];
      final long[] halos = new long[length];
      final long[] halosHigh = new long[length];
      for (int k = 0; k < length; ++k) {
        final Placement p = step.mPlacements.get(k);
        footprints[k] = p.mFootprint.longValue();
        halos[k] = p.mHalo.longValue();
        footprintsHigh[k] = p.mFootprint.shiftRight(Long.SIZE).longValue();
        halosHigh[k] = p.mHalo.shiftRight(Long.SIZE).longValue();
      }
      final long usable = step.mUsable.longValue();
      final long usableHigh = step.mUsable.shiftRight(Long.SIZE).longValue();
      for (int j = 0; j < counts.mKeys.length; ++j) {
        final long weight = counts.mCounts[j];
        if (weight != 0) {
          final long blocked = counts.mKeys[j];
          final long upper = counts.upper(j);
          final Z large = weight < 0 ? counts.mLarge[j] : null;
          next.add(advance(blocked, upper, step.mShift, usable), advanceUpper(upper, step.mShift, usableHigh), weight, large);
          if ((blocked & 1) == 0) {
            for (int k = 0; k < length; ++k) {
              if ((blocked & footprints[k]) == 0 && (upper & footprintsHigh[k]) == 0) {
                final long h = upper | halosHigh[k];
                next.add(advance(blocked | halos[k], h, step.mShift, usable),
                  advanceUpper(h, step.mShift, usableHigh), weight, large);
              }
            }
          }
        }
      }
      final DoubleWordWeights old = counts;
      counts = next;
      next = old;
    }
    return counts.zeroWeight();
  }

  private static Z countWide(final List<Step> steps) {
    Map<Z, Z> counts = Collections.singletonMap(Z.ZERO, Z.ONE);
    for (final Step step : steps) {
      final Map<Z, Z> next = new HashMap<>();
      for (final Map.Entry<Z, Z> entry : counts.entrySet()) {
        final Z blocked = entry.getKey();
        final Z weight = entry.getValue();
        final Z stay = step.mShift == 0 ? blocked.and(step.mUsable) : blocked.shiftRight(step.mShift).and(step.mUsable);
        next.merge(stay, weight, Z::add);
        if (!blocked.testBit(0)) {
          for (final Placement p : step.mPlacements) {
            if (blocked.and(p.mFootprint).isZero()) {
              next.merge(step.mShift == 0 ? stay.or(p.mHalo) : blocked.or(p.mHalo).shiftRight(step.mShift).and(step.mUsable),
                weight, Z::add);
            }
          }
        }
      }
      counts = next;
    }
    return counts.get(Z.ZERO);
  }

  Z count() {
    int width = 0;
    for (final List<Placement> placements : mAnchors.values()) {
      for (final Placement p : placements) {
        width = Math.max(width, p.mHalo.bitLength());
      }
    }
    return count(steps(mAnchors), width);
  }

  // Reuse a slot only after its old placement has retired. The supplied
  // masks remove retiring slots; new halos already use live slots only.
  Z countFixedSlots(final Z[] live) {
    final List<Step> steps = new ArrayList<>();
    int width = 0;
    for (final Map.Entry<Integer, List<Placement>> entry : mAnchors.entrySet()) {
      final Z keep = live[entry.getKey()];
      width = Math.max(width, keep.bitLength());
      steps.add(new Step(entry.getValue(), 0, keep));
    }
    return count(steps, width);
  }

  private static Z count(final List<Step> steps, final int width) {
    if (width <= Long.SIZE) {
      return countWords(steps);
    }
    return width <= 2 * Long.SIZE ? countDoubleWords(steps) : countWide(steps);
  }
}
