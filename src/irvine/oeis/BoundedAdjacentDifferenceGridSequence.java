package irvine.oeis;

import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;

/**
 * Counts square arrays whose horizontally or vertically adjacent entries differ by at most a bound.
 * @author Gregory Morse
 */
public class BoundedAdjacentDifferenceGridSequence extends Sequence0 {

  private static final int DENSE_LIMIT = 1500000;
  private final int mColors;
  private final Z[] mWeights;
  private final int[] mAllowed;
  private final int mAll;
  private int mN = -1;

  /**
   * Construct the sequence.
   * @param palette number of consecutive integer values
   * @param difference maximum permitted absolute difference
   */
  public BoundedAdjacentDifferenceGridSequence(final int palette, final int difference) {
    if (palette < 1 || difference < 0) {
      throw new IllegalArgumentException();
    }
    final int edge = Math.max(0, palette - 1 - difference);
    final int neutral = (int) Math.max(0L, palette - 2L * edge);
    mColors = neutral > 0 ? 2 * edge + 1 : palette;
    if (mColors > Integer.SIZE - 1) {
      throw new IllegalArgumentException();
    }
    mAll = (1 << mColors) - 1;
    mAllowed = new int[mColors];
    mWeights = new Z[mColors];
    final int[] value = new int[mColors];
    for (int c = 0; c < mColors; ++c) {
      value[c] = neutral > 0 && c > edge ? palette - mColors + c + 1 : c + 1;
      mWeights[c] = neutral > 0 && c == edge ? Z.valueOf(neutral) : Z.ONE;
    }
    for (int c = 0; c < mColors; ++c) {
      for (int d = 0; d < mColors; ++d) {
        if (Math.abs(value[c] - value[d]) <= difference) {
          mAllowed[c] |= 1 << d;
        }
      }
    }
  }

  private Z dense(final int width, final int size) {
    Z[] counts = new Z[size];
    Z[] next = new Z[size];
    int[] active = new int[size];
    int[] entered = new int[size];
    counts[0] = Z.ONE;
    int length = 1;
    for (int r = 0; r < width; ++r) {
      int place = 1;
      for (int c = 0; c < width; ++c, place *= mColors) {
        int nextLength = 0;
        final int leftPlace = c == 0 ? 1 : place / mColors;
        for (int i = 0; i < length; ++i) {
          final int state = active[i];
          final Z count = counts[state];
          counts[state] = null;
          final int north = state / place % mColors;
          final int left = state / leftPlace % mColors;
          final int base = state - north * place;
          int permitted = (r == 0 ? mAll : mAllowed[north]) & (c == 0 ? mAll : mAllowed[left]);
          while (permitted != 0) {
            final int v = Integer.numberOfTrailingZeros(permitted);
            permitted &= permitted - 1;
            final int index = base + v * place;
            final Z contribution = mWeights[v].equals(Z.ONE) ? count : count.multiply(mWeights[v]);
            if (next[index] == null) {
              next[index] = contribution;
              entered[nextLength++] = index;
            } else {
              next[index] = next[index].add(contribution);
            }
          }
        }
        final Z[] oldCounts = counts;
        counts = next;
        next = oldCounts;
        final int[] oldActive = active;
        active = entered;
        entered = oldActive;
        length = nextLength;
      }
    }
    Z total = Z.ZERO;
    for (int i = 0; i < length; ++i) {
      total = total.add(counts[active[i]]);
    }
    return total;
  }

  private Z sparse(final int width) {
    final char[] profile = new char[width];
    Map<String, Z> counts = Map.of(new String(profile), Z.ONE);
    for (int r = 0; r < width; ++r) {
      for (int c = 0; c < width; ++c) {
        final Map<String, Z> next = new HashMap<>();
        for (final Map.Entry<String, Z> e : counts.entrySet()) {
          final String state = e.getKey();
          state.getChars(0, width, profile, 0);
          int permitted = (r == 0 ? mAll : mAllowed[profile[c]]) & (c == 0 ? mAll : mAllowed[profile[c - 1]]);
          while (permitted != 0) {
            final int v = Integer.numberOfTrailingZeros(permitted);
            permitted &= permitted - 1;
            profile[c] = (char) v;
            next.merge(new String(profile), e.getValue().multiply(mWeights[v]), Z::add);
          }
        }
        counts = next;
      }
    }
    Z total = Z.ZERO;
    for (final Z count : counts.values()) {
      total = total.add(count);
    }
    return total;
  }

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ONE;
    }
    if (mColors == 1) {
      return mWeights[0].pow((long) mN * mN);
    }
    int size = 1;
    for (int i = 0; i < mN; ++i) {
      if (size > DENSE_LIMIT / mColors) {
        return sparse(mN);
      }
      size *= mColors;
    }
    return dense(mN, size);
  }
}
