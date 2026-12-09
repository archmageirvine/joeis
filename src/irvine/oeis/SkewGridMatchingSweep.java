package irvine.oeis;

import java.math.BigInteger;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;

/**
 * Sweeps a bounded-displacement grid in skew column order.
 * @author Gregory Morse
 */
final class SkewGridMatchingSweep {

  private final int mBreadth;
  private final int[] mStart;
  private final int mMaxStart;
  private final int mLeft;
  private final int[][] mChoices;
  private Map<BigInteger, Z> mPrefix = Map.of(BigInteger.ZERO, Z.ONE);
  private int mProcessed = 0;

  SkewGridMatchingSweep(final int breadth, final int shear, final int[][] moves) {
    mBreadth = breadth;
    mStart = new int[breadth];
    mMaxStart = Math.multiplyExact(Math.abs(shear), breadth - 1);
    final int minimum = Math.min(0, Math.multiplyExact(shear, breadth - 1));
    int left = 0;
    for (final int[] move : moves) {
      if (move[0] > -breadth && move[0] < breadth) {
        left = Math.max(left, Math.negateExact(shift(move, shear)));
      }
    }
    mLeft = left;
    mChoices = new int[breadth][];
    for (int r = 0; r < breadth; ++r) {
      mStart[r] = Math.subtractExact(Math.multiplyExact(shear, r), minimum);
      final int row = r;
      mChoices[r] = Arrays.stream(moves)
        .filter(m -> m[0] >= -row && m[0] < breadth - row)
        .mapToInt(m -> shift(m, shear)).distinct().toArray();
    }
  }

  private int shift(final int[] move, final int shear) {
    return Math.addExact(move[0], Math.multiplyExact(mBreadth,
      Math.addExact(move[1], Math.multiplyExact(shear, move[0]))));
  }

  private boolean inside(final int p, final int length) {
    final int column = Math.floorDiv(p, mBreadth) - mStart[Math.floorMod(p, mBreadth)];
    return column >= 0 && (length < 0 || column < length);
  }

  private Map<BigInteger, Z> advance(final Map<BigInteger, Z> states, final int p, final int length) {
    final boolean source = inside(p, length);
    final boolean targetExpires = inside(p - mLeft, length);
    BigInteger allowed = BigInteger.ZERO;
    if (source) {
      for (final int offset : mChoices[p % mBreadth]) {
        if (inside(Math.addExact(p, offset), length)) {
          allowed = allowed.setBit(offset + mLeft);
        }
      }
    }
    final Map<BigInteger, Z> next = new HashMap<>();
    for (final Map.Entry<BigInteger, Z> e : states.entrySet()) {
      final BigInteger used = e.getKey();
      final boolean occupied = used.testBit(0);
      if (occupied && !targetExpires) {
        continue; // An untrimmed prefix used a target outside this finite strip.
      }
      final BigInteger survivors = used.shiftRight(1);
      if (targetExpires && !occupied) {
        if (allowed.testBit(0)) {
          next.merge(survivors, e.getValue(), Z::add);
        }
      } else if (!source) {
        next.merge(survivors, e.getValue(), Z::add);
      } else {
        BigInteger free = allowed.andNot(used);
        while (free.signum() != 0) {
          final int bit = free.getLowestSetBit();
          next.merge(survivors.setBit(bit - 1), e.getValue(), Z::add);
          free = free.clearBit(bit);
        }
      }
    }
    return next;
  }

  // Terms requested in nondecreasing order reuse the same infinite-prefix transfer.
  Z count(final int length) {
    final int cut = Math.multiplyExact(length, mBreadth);
    if (cut < mProcessed) {
      throw new IllegalArgumentException("The strip lengths must not decrease");
    }
    for (; mProcessed < cut && !mPrefix.isEmpty(); ++mProcessed) {
      mPrefix = advance(mPrefix, mProcessed, -1);
    }
    Map<BigInteger, Z> finite = mPrefix;
    final int stop = Math.addExact(Math.multiplyExact(Math.addExact(length, mMaxStart), mBreadth), mLeft);
    for (int p = cut; p < stop && !finite.isEmpty(); ++p) {
      finite = advance(finite, p, length);
    }
    return finite.getOrDefault(BigInteger.ZERO, Z.ZERO);
  }
}
