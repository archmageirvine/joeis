package irvine.oeis.array;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * Rectangles where each positive entry z has another z at Manhattan distance z.
 * @author Gregory Morse
 */
public class CityBlockMatches extends UpperLeftTriangle {

  private final int mMin;
  private final int mMax;
  private int mWidth;
  private int mHeight;
  private int mBottom;
  private Map<String, Z> mCounts;

  /**
   * Construct the array by antidiagonals.
   * @param min smallest allowed entry
   * @param max largest allowed entry
   */
  public CityBlockMatches(final int min, final int max) {
    super(1, 1, 1, -1);
    hasRAM(true);
    mMin = min;
    mMax = max;
  }

  private boolean hasFuture(final int row, final int col, final int z) {
    final int down = Math.min(z, mBottom - row);
    final int across = z - down;
    return col + across < mWidth || (down > 0 && col >= across);
  }

  // On the last row only the reflected partner to the right can still help.
  private boolean hasLater(final int back, final int col, final int age, final int z) {
    final int from = col + back * mWidth - age;
    return from > col && from + z - back < mWidth;
  }

  // The low bit marks an unmet requirement. Retain satisfied cells too,
  // until their last possible partner has been processed.
  private String append(final String state, final int col, final int value, final char[] buffer) {
    int pending = value == 0 ? 0 : 1;
    for (int j = 0; j < state.length(); ++j) {
      final int code = state.charAt(j);
      if (code != 0) {
        final int z = code >>> 1;
        final int age = j + 1;
        final int back = (age + mWidth - 1 - col) / mWidth;
        final boolean neighbor = back + Math.abs(age - back * mWidth) == z;
        final boolean match = value == z && neighbor;
        if (match) {
          pending = 0;
        }
        if (age == z * mWidth || (mHeight == mBottom && neighbor && !hasLater(back, col, age, z))) {
          if (!match && (code & 1) != 0) {
            return null;
          }
        } else {
          buffer[age] = (char) (match ? 2 * z : code);
        }
      }
    }
    if (value != 0 && hasFuture(mHeight, col, value)) {
      buffer[0] = (char) (2 * value + pending);
    } else if (pending != 0) {
      return null;
    }
    return new String(buffer);
  }

  private static boolean complete(final String state) {
    for (int j = 0; j < state.length(); ++j) {
      if ((state.charAt(j) & 1) != 0) {
        return false;
      }
    }
    return true;
  }

  private void advance(final int col) {
    final Map<String, Z> next = new HashMap<>();
    final char[] buffer = new char[mWidth * mMax];
    for (final Map.Entry<String, Z> entry : mCounts.entrySet()) {
      for (int z = mMin; z <= mMax; ++z) {
        Arrays.fill(buffer, (char) 0);
        final String key = append(entry.getKey(), col, z, buffer);
        if (key != null) {
          next.merge(key, entry.getValue(), Z::add);
        }
      }
    }
    mCounts = next;
  }

  @Override
  public Z matrixElement(final int i, final int j) {
    final int width = Math.min(i, j);
    final int height = Math.max(i, j);
    // For narrow strips retain a frontier for the next height. On wider
    // rectangles use the bottom boundary to prune unreachable partners.
    if (width != mWidth || height < mHeight || height > mBottom) {
      mWidth = width;
      mHeight = 0;
      mBottom = width * mMax <= 9 ? Integer.MAX_VALUE : height;
      mCounts = Map.of(new String(new char[width * mMax]), Z.ONE);
    }
    while (mHeight < height) {
      ++mHeight;
      for (int col = 0; col < width; ++col) {
        advance(col);
      }
    }
    Z total = Z.ZERO;
    for (final Map.Entry<String, Z> entry : mCounts.entrySet()) {
      if (complete(entry.getKey())) {
        total = total.add(entry.getValue());
      }
    }
    return total;
  }
}
