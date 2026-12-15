package irvine.oeis;

import java.util.HashMap;
import java.util.Map;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;

/**
 * Proper colorings of a cylindrical grid up to permutation of the colors.
 * Positions on the cylinder are distinguished.
 * @author Gregory Morse
 */
public class CylinderColorings extends Sequence1 {

  private final int mWidth;
  private final boolean mClose;
  private final int mSize;
  private final Z mFactorial;
  private final Map<Integer, Z> mWeights = new HashMap<>();
  private final Map<Integer, Map<Long, Z>> mStates = new HashMap<>();

  /**
   * Construct the sequence.
   * @param colors maximum number of colors
   * @param width fixed side length
   * @param close true if the variable side is circular (length n + 1)
   */
  public CylinderColorings(final int colors, final int width, final boolean close) {
    mWidth = width;
    mClose = close;
    mSize = close ? 2 * width : width;
    if (width < 2 || mSize > 16) {
      throw new IllegalArgumentException();
    }
    mFactorial = Functions.FACTORIAL.z(colors);
    // Burnside: a permutation with q fixed points permits exactly q colors.
    Z derangements = Z.ONE;
    for (int q = colors; q >= 2; --q) {
      if (!derangements.isZero()) {
        mWeights.put(q, Binomial.binomial(colors, q).multiply(derangements));
        long start = 0;
        for (int j = 0; j < mSize; ++j) {
          start |= (long) (j % width) << (4 * j);
        }
        mStates.put(q, Map.of(start, Z.ONE));
      }
      final int k = colors - q + 1;
      derangements = derangements.multiply(k).add((k & 1) == 0 ? 1 : -1);
    }
  }

  // Each nibble names the least position in its connected component.
  private int label(final long state, final int j) {
    return (int) (state >>> (4 * j)) & 15;
  }

  private long replace(final long state, final int from, final int to) {
    long result = state;
    for (int j = from; j < mSize; ++j) {
      if (label(state, j) == from) {
        result ^= (long) (from ^ to) << (4 * j);
      }
    }
    return result;
  }

  private Map<Long, Z> edge(final Map<Long, Z> states, final int i, final int j) {
    final Map<Long, Z> result = new HashMap<>();
    // Inclusion-exclusion for the forbidden equality of adjacent colors.
    for (final Map.Entry<Long, Z> e : states.entrySet()) {
      final long s = e.getKey();
      final int a = label(s, i);
      final int b = label(s, j);
      if (a != b) {
        result.merge(s, e.getValue(), Z::add);
        result.merge(replace(s, Math.max(a, b), Math.min(a, b)), e.getValue().negate(), Z::add);
      }
    }
    result.values().removeIf(Z::isZero);
    return result;
  }

  private Map<Long, Z> forget(final Map<Long, Z> states, final int i, final int q, final boolean extend) {
    final Map<Long, Z> result = new HashMap<>();
    for (final Map.Entry<Long, Z> e : states.entrySet()) {
      final long s = e.getKey();
      long t = s;
      if (label(s, i) == i) {
        for (int k = i + 1; k < mSize; ++k) {
          if (label(s, k) == i) {
            t = replace(s, i, k);
            break;
          }
        }
      }
      t ^= (long) (label(t, i) ^ i) << (4 * i);
      // A component leaving the frontier can be colored in q ways.
      result.merge(t, t == s ? e.getValue().multiply(q) : e.getValue(), Z::add);
      if (extend) {
        result.merge(s, e.getValue().negate(), Z::add);
      }
    }
    result.values().removeIf(Z::isZero);
    return result;
  }

  // A term identifying the ends of a pending edge cancels in its
  // inclusion-exclusion step. Rows on opposite sides of the cut are
  // not adjacent until the sweep reaches the end.
  private boolean forbidden(final long s, final int cut) {
    for (int k = 1; k < mWidth; ++k) {
      if (k != cut && label(s, k - 1) == label(s, k)) {
        return true;
      }
      if (mClose && label(s, mWidth + k - 1) == label(s, mWidth + k)) {
        return true;
      }
    }
    return !mClose && cut == mWidth && label(s, 0) == label(s, mWidth - 1);
  }

  private Map<Long, Z> sweep(final Map<Long, Z> states, final int q, final boolean extend, final boolean first) {
    Map<Long, Z> current = states;
    for (int j = 0; j < mWidth; ++j) {
      if (!first && j + 1 < mWidth) {
        current = edge(current, j, j + 1);
      }
      if (!mClose && j == 0 && mWidth > 2) {
        current = edge(current, 0, mWidth - 1);
      }
      if (mClose && !extend) {
        current = edge(current, j, mWidth + j);
      }
      current = forget(current, j, q, extend);
      if (extend) {
        final int cut = j + 1;
        current.keySet().removeIf(s -> forbidden(s, cut));
      }
    }
    return current;
  }

  private Z finish(final Map<Long, Z> states, final int q) {
    Map<Long, Z> current = sweep(states, q, false, false);
    // When extending around the cylinder the second half of the frontier
    // retains the initial column. Its internal edges were deferred until now.
    if (mClose) {
      for (int j = mWidth; j < mSize; ++j) {
        if (j + 1 < mSize) {
          current = edge(current, j, j + 1);
        }
        current = forget(current, j, q, false);
      }
    }
    return current.isEmpty() ? Z.ZERO : current.values().iterator().next();
  }

  private int mN;

  @Override
  public Z next() {
    ++mN;
    Z sum = Z.ZERO;
    for (final Map.Entry<Integer, Z> e : mWeights.entrySet()) {
      final int q = e.getKey();
      if (q == 2) {
        if (((mClose ? mN + 1 : mWidth) & 1) == 0) {
          sum = sum.add(e.getValue().multiply2());
        }
        continue;
      }
      Map<Long, Z> states = mStates.get(q);
      if (mClose || mN > 1) {
        states = sweep(states, q, true, mN == 1);
        mStates.put(q, states);
      }
      sum = sum.add(finish(states, q).multiply(e.getValue()));
    }
    return sum.divide(mFactorial);
  }
}
