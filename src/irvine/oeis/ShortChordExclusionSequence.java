package irvine.oeis;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * Counts perfect matchings with no short chords on a line or a labeled circle.
 * @author Gregory Morse
 */
public class ShortChordExclusionSequence extends AbstractSequence {

  private static final class Transfer {
    private final int mDistance;
    private final int mWidth;
    private final int mStarts;
    private final Map<Integer, Z> mTotals = new HashMap<>();
    private Z[] mState;
    private Z[] mBuffer;
    private int mPositions = 0;
    private int mCapacity = 0;
    private int mBits;
    private Z mDigitMask;

    private Transfer(final int distance, final boolean circular) {
      mDistance = distance;
      mWidth = 1 << distance;
      mStarts = circular ? mWidth : 1;
    }

    private void reset(final int pairs) {
      mCapacity = Math.max(1, Math.multiplyExact(2, Integer.highestOneBit(pairs - 1)));
      // Bound the matchings on the scan interval plus its frontier.
      // The first vertex can be skipped or matched to at most distance others.
      Z shorter = Z.ONE;
      Z bound = Z.ONE;
      for (int length = 2; length <= 2 * mCapacity + mDistance; ++length) {
        final Z next = bound.add(shorter.multiply(mDistance));
        shorter = bound;
        bound = next;
      }
      // Allow the sum over all boundary masks without packing carries.
      mBits = bound.bitLength() + (mStarts == 1 ? 0 : mDistance);
      mDigitMask = Z.ONE.shiftLeft(mBits).subtract(1);
      mState = new Z[Math.multiplyExact(mStarts, mWidth)];
      mBuffer = new Z[mState.length];
      for (int i = 0; i < mStarts; ++i) {
        mState[i * mWidth + i] = Z.ONE;
      }
      mPositions = 0;
    }

    private void add(final int index, final Z value) {
      mBuffer[index] = mBuffer[index] == null ? value : mBuffer[index].add(value);
    }

    private void advance() {
      Arrays.fill(mBuffer, null);
      for (int start = 0; start < mStarts; ++start) {
        final int off = start * mWidth;
        for (int used = 0; used < mWidth; ++used) {
          final Z count = mState[off + used];
          if (count != null) {
            final int rest = used >>> 1;
            add(off + rest, count);
            if ((used & 1) == 0) {
              // The current vertex is free. Match it to any free future
              // vertex at distance at most mDistance, or skip it.
              final Z edge = count.shiftLeft(mBits);
              int choices = (mWidth - 1) ^ rest;
              while (choices != 0) {
                final int bit = Integer.lowestOneBit(choices);
                add(off + (rest | bit), edge);
                choices ^= bit;
              }
            }
          }
        }
      }
      final Z[] old = mState;
      mState = mBuffer;
      mBuffer = old;
      ++mPositions;
    }

    private Z count(final int pairs) {
      final Z known = mTotals.get(pairs);
      if (known != null) {
        return known;
      }
      if (2L * pairs < mPositions) {
        final Z value = new Transfer(mDistance, mStarts != 1).count(pairs);
        mTotals.put(pairs, value);
        return value;
      }
      if (pairs > mCapacity) {
        reset(pairs);
      }
      while (mPositions < 2 * pairs) {
        advance();
      }
      Z polynomial = Z.ZERO;
      // On a line the boundary is empty. On a circle the ending mask
      // must reproduce the preoccupied first positions.
      for (int start = 0; start < mStarts; ++start) {
        final Z value = mState[start * mWidth + start];
        if (value != null) {
          polynomial = polynomial.add(value);
        }
      }
      Z completions = Functions.MULTIFACTORIAL.z(2, 2L * pairs - 1);
      Z total = Z.ZERO;
      for (int j = 0; j <= pairs && !polynomial.isZero(); ++j) {
        final Z contribution = polynomial.and(mDigitMask).multiply(completions);
        total = (j & 1) == 0 ? total.add(contribution) : total.subtract(contribution);
        polynomial = polynomial.shiftRight(mBits);
        if (j < pairs) {
          completions = completions.divide(2L * (pairs - j) - 1);
        }
      }
      mTotals.put(pairs, total);
      return total;
    }
  }

  private static final class CyclicMatching {
    private final long mNeighbors;
    private final long[] mKeys;
    private final Z[] mValues;

    private CyclicMatching(final int vertices, final int minimum) {
      mNeighbors = ((1L << (vertices - 2 * minimum + 1)) - 1) << minimum;
      mKeys = new long[1 << Math.min(21, vertices / 2 + 2)];
      mValues = new Z[mKeys.length];
    }

    private Z count(final long remaining) {
      if (remaining == 0) {
        return Z.ONE;
      }
      // Vertices on the circle can be rotated or reflected without
      // changing the count. Expose a remaining vertex at position zero.
      final long forward = remaining >>> Long.numberOfTrailingZeros(remaining);
      final long reversed = Long.reverse(remaining);
      final long key = Math.min(forward, reversed >>> Long.numberOfTrailingZeros(reversed));
      final int slot = Long.hashCode(key * 0x9e3779b97f4a7c15L) & (mKeys.length - 1);
      if (mKeys[slot] == key) {
        return mValues[slot];
      }
      long mates = key & mNeighbors;
      Z total = Z.ZERO;
      while (mates != 0) {
        final long mate = Long.lowestOneBit(mates);
        total = total.add(count(key ^ 1L ^ mate));
        mates ^= mate;
      }
      // Collisions can evict memoized values, never affect the result.
      mKeys[slot] = key;
      mValues[slot] = total;
      return total;
    }
  }

  private static Z matching(final Z[] neighbors, final Z remaining, final Map<Z, Z> cache) {
    if (remaining.isZero()) {
      return Z.ONE;
    }
    final Z known = cache.get(remaining);
    if (known != null) {
      return known;
    }
    int pivot = -1;
    int degree = Integer.MAX_VALUE;
    Z choices = Z.ZERO;
    Z scan = remaining;
    while (!scan.isZero()) {
      final int v = scan.getLowestSetBit();
      scan = scan.clearBit(v);
      final Z mates = neighbors[v].and(remaining);
      final int d = mates.bitCount();
      if (d == 0) {
        cache.put(remaining, Z.ZERO);
        return Z.ZERO;
      } else if (d < degree) {
        degree = d;
        pivot = v;
        choices = mates;
      }
    }
    final Z rest = remaining.clearBit(pivot);
    Z count = Z.ZERO;
    while (!choices.isZero()) {
      final int w = choices.getLowestSetBit();
      count = count.add(matching(neighbors, rest.clearBit(w), cache));
      choices = choices.clearBit(w);
    }
    cache.put(remaining, count);
    return count;
  }

  private Z wide(final int pairs, final int minimum) {
    final int vertices = 2 * pairs;
    if (mCircular && vertices <= 62) {
      return new CyclicMatching(vertices, minimum).count((1L << vertices) - 1);
    }
    final Z[] neighbors = new Z[vertices];
    for (int i = 0; i < vertices; ++i) {
      Z row = Z.ZERO;
      for (int j = 0; j < vertices; ++j) {
        final int distance = Math.abs(j - i);
        if ((mCircular ? Math.min(distance, vertices - distance) : distance) >= minimum) {
          row = row.setBit(j);
        }
      }
      neighbors[i] = row;
    }
    return matching(neighbors, Z.ONE.shiftLeft(vertices).subtract(1), new HashMap<>());
  }

  private final int mMinimum;
  private final boolean mCircular;
  private final boolean mExact;
  private final Map<Integer, Transfer> mTransfers = new HashMap<>();
  private final Map<Integer, Z> mRow = new HashMap<>();
  private int mN;
  private int mK;

  /**
   * Construct the sequence.
   * @param offset sequence offset
   * @param minimum minimum allowed length, or zero to read the triangle
   * @param circular use the shorter of the two circular distances
   */
  public ShortChordExclusionSequence(final int offset, final int minimum, final boolean circular) {
    this(offset, minimum, circular, false);
  }

  /**
   * Construct the distribution of shortest chord lengths.
   * @param offset sequence offset
   * @param minimum minimum allowed length, or zero to read the triangle
   * @param circular use the shorter of the two circular distances
   * @param exact require that a chord of the specified minimum length occurs
   */
  protected ShortChordExclusionSequence(final int offset, final int minimum, final boolean circular, final boolean exact) {
    super(offset);
    mMinimum = minimum;
    mCircular = circular;
    mExact = exact;
    mN = offset - 1;
    mK = mN;
  }

  private Z atLeast(final int pairs, final int minimum) {
    if (minimum > pairs) {
      return Z.ZERO;
    }
    final int excess = pairs - minimum;
    if (excess == 0) {
      return Z.ONE;
    }
    // Sullivan, "Linear chord diagrams with long chords", Theorem 2.
    if (!mCircular && pairs > 3L * excess) {
      final int base = 3 * excess;
      return atLeast(base, base - excess).multiply(Z.valueOf(excess + 1L).pow(pairs - base));
    }
    final int distance = minimum - 1;
    if (distance > (mCircular ? 9 : 13)) {
      return wide(pairs, minimum);
    }
    return mTransfers.computeIfAbsent(distance, d -> new Transfer(d, mCircular)).count(pairs);
  }

  @Override
  public Z next() {
    if (mMinimum > 0) {
      ++mN;
      mK = mMinimum;
    } else if (mK >= mN) {
      ++mN;
      mK = mExact ? 0 : 1;
      mRow.clear();
    } else {
      ++mK;
    }
    if (mN == 0) {
      return Z.ONE;
    }
    if (mK == 0) {
      return Z.ZERO;
    }
    if (mExact) {
      return mRow.computeIfAbsent(mK, k -> atLeast(mN, k))
        .subtract(mRow.computeIfAbsent(mK + 1, k -> atLeast(mN, k)));
    }
    return atLeast(mN, mK);
  }
}
