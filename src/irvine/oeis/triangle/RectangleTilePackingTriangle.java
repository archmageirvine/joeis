package irvine.oeis.triangle;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.BiFunction;

import irvine.math.z.Z;

/**
 * Pack congruent square tiles in a fixed-width rectangle, up to independent
 * reflections in the two coordinate axes.
 * @author Gregory Morse
 */
public class RectangleTilePackingTriangle extends LambdaTable {

  /**
   * Construct the table by board length and number of tiles.
   * @param size side length of each tile
   * @param width width of the board
   */
  protected RectangleTilePackingTriangle(final int size, final int width) {
    super(size, size, n -> new Integer[] {0, n < size ? -1 : n / size * (width / size)}, new Rows(size, width));
    if (size < 1 || size > width) {
      throw new IllegalArgumentException("Expected 1 <= tile size <= board width");
    }
  }

  private static final class Rows implements BiFunction<Integer, Integer, Z> {
    private final int mSize;
    private final int mWidth;
    private int mN = -1;
    private Z[] mRow;

    private Rows(final int size, final int width) {
      mSize = size;
      mWidth = width;
    }

    @Override
    public Z apply(final Integer n, final Integer k) {
      if (n != mN) {
        mRow = orbits(n, mWidth, mSize);
        mN = n;
      }
      return mRow[k];
    }
  }

  private enum Symmetry {
    IDENTITY, ROW_REFLECTION, COLUMN_REFLECTION, HALF_TURN;

    private int image(final int r, final int c, final int rows, final int cols) {
      switch (this) {
        case IDENTITY:
          return r * cols + c;
        case ROW_REFLECTION:
          return (rows - 1 - r) * cols + c;
        case COLUMN_REFLECTION:
          return r * cols + cols - 1 - c;
        default:
          return (rows - 1 - r) * cols + cols - 1 - c;
      }
    }
  }

  private static final class Orbit {
    private final int mAnchor;
    private final int mWeight;

    private Orbit(final int anchor, final int weight) {
      mAnchor = anchor;
      mWeight = weight;
    }
  }

  private static void add(final Map<Z, Z[]> states, final Z key, final Z[] counts, final int shift) {
    final Z[] into = states.computeIfAbsent(key, k -> new Z[counts.length]);
    for (int k = 0; k + shift < counts.length; ++k) {
      if (counts[k] != null) {
        final int t = k + shift;
        into[t] = into[t] == null ? counts[k] : into[t].add(counts[k]);
      }
    }
  }

  private static Z[] fixed(final int rows, final int cols, final int size, final int degree, final Symmetry symmetry) {
    final int[] owner = new int[Math.multiplyExact(rows, cols)];
    Arrays.fill(owner, -1);
    final List<Orbit> orbits = new ArrayList<>();
    for (int a = 0; a < owner.length; ++a) {
      if (owner[a] == -1) {
        int b = a;
        int weight = 0;
        boolean valid = true;
        do {
          ++weight;
          b = symmetry.image(b / cols, b % cols, rows, cols);
          if (b != a && Math.abs(a / cols - b / cols) < size && Math.abs(a % cols - b % cols) < size) {
            valid = false;
          }
        } while (b != a);
        final int id = valid ? orbits.size() : -2;
        if (valid) {
          orbits.add(new Orbit(a, weight));
        }
        do {
          owner[b] = id;
          b = symmetry.image(b / cols, b % cols, rows, cols);
        } while (b != a);
      }
    }

    // Future orbits blocked by the selected prefix form the state. Its weights
    // track the number of individual tiles, not the number of selected orbits.
    final Z[] initial = new Z[degree + 1];
    initial[0] = Z.ONE;
    Map<Z, Z[]> states = new HashMap<>();
    states.put(Z.ZERO, initial);
    for (int i = 0; i < orbits.size(); ++i) {
      final Orbit orbit = orbits.get(i);
      final int r = orbit.mAnchor / cols;
      final int c = orbit.mAnchor % cols;
      Z conflicts = Z.ZERO;
      // By symmetry it suffices to find overlaps with one tile of the orbit.
      for (int u = Math.max(0, r - size + 1); u < Math.min(rows, r + size); ++u) {
        for (int v = Math.max(0, c - size + 1); v < Math.min(cols, c + size); ++v) {
          final int j = owner[u * cols + v];
          if (j > i) {
            conflicts = conflicts.setBit(j);
          }
        }
      }
      final Map<Z, Z[]> next = new HashMap<>();
      for (final Map.Entry<Z, Z[]> e : states.entrySet()) {
        final Z blocked = e.getKey();
        final Z[] counts = e.getValue();
        if (blocked.testBit(i)) {
          add(next, blocked.clearBit(i), counts, 0);
        } else {
          add(next, blocked, counts, 0);
          add(next, blocked.or(conflicts), counts, orbit.mWeight);
        }
      }
      states = next;
    }
    return states.get(Z.ZERO);
  }

  private static Z[] orbits(final int height, final int width, final int size) {
    final int degree = Math.multiplyExact(height / size, width / size);
    final Z[] sum = new Z[degree + 1];
    Arrays.fill(sum, Z.ZERO);
    for (final Symmetry sym : Symmetry.values()) {
      final Z[] counts = fixed(height - size + 1, width - size + 1, size, degree, sym);
      for (int k = 0; k <= degree; ++k) {
        if (counts[k] != null) {
          sum[k] = sum[k].add(counts[k]);
        }
      }
    }
    for (int k = 0; k <= degree; ++k) {
      sum[k] = sum[k].divide(4);
    }
    return sum;
  }
}
