package irvine.oeis.a383;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import irvine.math.z.Z;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * A383338 Square array read by antidiagonals, where the n-th row is the coordination sequence of a certain tiling with an n-dimensional analog of the X pentomino (or Greek cross), n &gt;= 1.
 * @author Gregory Morse
 */
public class A383338 extends UpperLeftTriangle {

  private static final class Vertex {
    private final int[] mCoordinates;

    private Vertex(final int[] coordinates) {
      mCoordinates = coordinates;
    }

    private Vertex move(final int[] directions) {
      final int[] coordinates = mCoordinates.clone();
      for (final int dir : directions) {
        coordinates[Math.abs(dir) - 1] += Integer.signum(dir);
      }
      return new Vertex(coordinates);
    }

    @Override
    public boolean equals(final Object obj) {
      return obj instanceof Vertex && Arrays.equals(mCoordinates, ((Vertex) obj).mCoordinates);
    }

    @Override
    public int hashCode() {
      return Arrays.hashCode(mCoordinates);
    }
  }

  private static final class Shells {
    private final List<int[]> mDirections = new ArrayList<>();
    private final List<Z> mCounts = new ArrayList<>();
    private Set<Vertex> mPrevious = Set.of();
    private Set<Vertex> mCurrent;

    private Shells(final int n) {
      final int modulus = 2 * n + 1;
      // The signed unit directions have distinct nonzero residues.
      // No distinct centers are at L1 distance at most two. Facet
      // contact is exactly a displacement of three unit directions.
      for (int i = -n; i <= n; ++i) {
        if (i != 0) {
          for (int j = i; j <= n; ++j) {
            if (j != 0) {
              final int r = Math.floorMod(-i - j, modulus);
              final int k = r > n ? r - modulus : r;
              if (k != 0 && k >= j) {
                mDirections.add(new int[] {i, j, k});
              }
            }
          }
        }
      }
      mCurrent = Set.of(new Vertex(new int[n]));
      mCounts.add(Z.ONE);
    }

    private Z count(final int distance) {
      while (distance >= mCounts.size()) {
        final Set<Vertex> next = new HashSet<>();
        for (final Vertex point : mCurrent) {
          for (final int[] directions : mDirections) {
            final Vertex child = point.move(directions);
            if (!mPrevious.contains(child) && !mCurrent.contains(child)) {
              next.add(child);
            }
          }
        }
        mPrevious = mCurrent;
        mCurrent = next;
        mCounts.add(Z.valueOf(mCurrent.size()));
      }
      return mCounts.get(distance);
    }
  }

  private final Map<Integer, Shells> mRows = new HashMap<>();

  /** Construct the sequence. */
  public A383338() {
    super(1, 1, 0, -1);
    hasRAM(true);
  }

  @Override
  public Z matrixElement(final int n, final int k) {
    return mRows.computeIfAbsent(n, Shells::new).count(k);
  }
}
