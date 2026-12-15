package irvine.oeis;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;

/**
 * Triangular colorings up to relabeling with exactly one occurrence of
 * each selected type of elementary triangle.
 * @author Gregory Morse
 */
public class TriangularColorPatterns extends Sequence1 {

  /** Orientations of the elementary triangles to inspect. */
  public enum Orientation {
    /** Apex above the base. */
    UPRIGHT,
    /** Apex below the base. */
    INVERTED,
    /** Both orientations. */
    BOTH
  }

  private final int mColors;
  private final Orientation mOrientation;
  private final int mRequired;
  private int mSide = 0;
  private Map<String, Z> mCounts = new HashMap<>();

  /**
   * Construct the sequence.
   * @param colors maximum number of colors
   * @param orientation triangles to inspect
   * @param equal require exactly one constant triangle
   * @param different require exactly one triangle of three distinct colors
   */
  public TriangularColorPatterns(final int colors, final Orientation orientation, final boolean equal, final boolean different) {
    mColors = colors;
    mOrientation = orientation;
    mRequired = (equal ? 1 : 0) | (different ? 2 : 0);
    // The first two characters store the number of colors used so far
    // and a bit for each pattern already encountered.
    mCounts.put(new String(new char[2]), Z.ONE);
  }

  private int mark(final int flags, final int x, final int y, final int z) {
    final int pattern = x == y && y == z ? 1 : x != y && y != z && x != z ? 2 : 0;
    return (flags & pattern) != 0 ? -1 : flags | (pattern & mRequired);
  }

  private void extend(final int column) {
    final Map<String, Z> next = new HashMap<>();
    final char[] names = new char[mColors + 1];
    final char[] key = new char[mSide + 2];
    for (final Map.Entry<String, Z> entry : mCounts.entrySet()) {
      final String state = entry.getKey();
      final int used = state.charAt(0);
      int active = 0;
      for (int j = 2; j < state.length(); ++j) {
        active = Math.max(active, state.charAt(j) + 1);
      }
      // Choose a color on the frontier, an old color absent from it,
      // or the unique next new color in order of first appearance.
      for (int c = 0; c <= active + 1; ++c) {
        final boolean fresh = c > active;
        final int weight = c == active ? used - active : 1;
        if (weight != 0 && (!fresh || used < mColors)) {
          int flags = state.charAt(1);
          if (column > 0) {
            final int above = state.charAt(column + 2);
            if (mOrientation != Orientation.INVERTED) {
              flags = mark(flags, above, state.charAt(column + 1), c);
            }
            if (flags >= 0 && column + 1 < mSide && mOrientation != Orientation.UPRIGHT) {
              flags = mark(flags, above, state.charAt(column + 3), c);
            }
          }
          if (flags >= 0) {
            key[0] = (char) (fresh ? used + 1 : used);
            key[1] = (char) flags;
            // Keep the new row through the current site and the old
            // row beyond it, renaming active colors by first occurrence.
            Arrays.fill(names, (char) 0);
            char label = 0;
            for (int j = 0; j < mSide; ++j) {
              final int x = j == column ? c : state.charAt(j + (column == 0 ? 1 : 2));
              if (names[x] == 0) {
                names[x] = ++label;
              }
              key[j + 2] = (char) (names[x] - 1);
            }
            next.merge(new String(key), entry.getValue().multiply(weight), Z::add);
          }
        }
      }
    }
    mCounts = next;
  }

  @Override
  public Z next() {
    ++mSide;
    for (int j = 0; j < mSide; ++j) {
      extend(j);
    }
    Z total = Z.ZERO;
    for (final Map.Entry<String, Z> entry : mCounts.entrySet()) {
      if (entry.getKey().charAt(1) == mRequired) {
        total = total.add(entry.getValue());
      }
    }
    return total;
  }
}
