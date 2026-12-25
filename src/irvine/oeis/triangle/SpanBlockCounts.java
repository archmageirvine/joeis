package irvine.oeis.triangle;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a000.A000670;
import irvine.util.Pair;

/**
 * Counts set partitions whose blocks span at most a given number of positions.
 * @author Gregory Morse
 */
public final class SpanBlockCounts {
  private final boolean mOrdered;
  private final A000670 mFubini = new A000670();
  private final Map<Integer, Column> mColumns = new HashMap<>();

  /**
   * Choose whether the blocks are ordered.
   * @param ordered true to count all orderings of the blocks
   */
  public SpanBlockCounts(final boolean ordered) {
    mOrdered = ordered;
  }

  private Map<Pair<BigInteger, Pair<Integer, Integer>>, Z> advance(
      final Map<Pair<BigInteger, Pair<Integer, Integer>>, Z> states, final BigInteger mask, final boolean finalBirth) {
    final Map<Pair<BigInteger, Pair<Integer, Integer>>, Z> next = new HashMap<>();
    for (final Map.Entry<Pair<BigInteger, Pair<Integer, Integer>>, Z> entry : states.entrySet()) {
      final BigInteger births = entry.getKey().left();
      final Pair<Integer, Integer> counts = entry.getKey().right();
      final int choices = births.bitCount() + counts.left();
      final BigInteger ages = births.shiftLeft(1).and(mask);
      if (choices != 0) {
        next.merge(new Pair<>(ages, counts), entry.getValue().multiply(choices), Z::add);
      }
      final int blocks = counts.right() + (mOrdered ? 1 : 0);
      if (finalBirth) {
        next.merge(new Pair<>(ages, new Pair<>(counts.left() + 1, blocks)), entry.getValue(), Z::add);
      } else {
        next.merge(new Pair<>(ages.setBit(0), new Pair<>(0, blocks)), entry.getValue(), Z::add);
      }
    }
    return next;
  }

  private final class Column {
    private final int mCap;
    private final BigInteger mMask;
    private final List<Z> mTotals = new ArrayList<>();
    private Map<Pair<BigInteger, Pair<Integer, Integer>>, Z> mPrefix = Map.of(new Pair<>(BigInteger.ZERO, new Pair<>(0, 0)), Z.ONE);

    private Column(final int cap) {
      mCap = cap;
      mMask = BigInteger.ONE.shiftLeft(cap - 1).subtract(BigInteger.ONE);
    }

    private Z get(final int n) {
      final int index = n - mCap;
      while (mTotals.size() < index) {
        // Move the frontier one position, then give births in the suffix
        // no expiration: their last possible position is beyond the input.
        mPrefix = advance(mPrefix, mMask, false);
        Map<Pair<BigInteger, Pair<Integer, Integer>>, Z> suffix = mPrefix;
        for (int j = 0; j < mCap; ++j) {
          suffix = advance(suffix, mMask, true);
        }
        Z total = Z.ZERO;
        for (final Map.Entry<Pair<BigInteger, Pair<Integer, Integer>>, Z> entry : suffix.entrySet()) {
          total = total.add(mOrdered ? entry.getValue().multiply(Functions.FACTORIAL.z(entry.getKey().right().right())) : entry.getValue());
        }
        mTotals.add(total);
      }
      return mTotals.get(index - 1);
    }
  }

  /**
   * Count partitions with maximum block span bounded by cap.
   * @param n number of labels
   * @param cap bound on largest label minus smallest plus one
   * @return the number of partitions
   */
  public Z atMost(final int n, final int cap) {
    if (n == 0) {
      return Z.ONE;
    }
    if (cap == 0) {
      return Z.ZERO;
    }
    if (cap == 1) {
      return mOrdered ? Functions.FACTORIAL.z(n) : Z.ONE;
    }
    if (cap >= n) {
      return mOrdered ? mFubini.a(n) : Functions.BELL.z(n);
    }
    return mColumns.computeIfAbsent(cap, Column::new).get(n);
  }
}
