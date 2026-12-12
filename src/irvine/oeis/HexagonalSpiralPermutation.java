package irvine.oeis;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.TreeSet;

import irvine.math.lattice.EisensteinSpiralGeometry;
import irvine.math.z.Z;

/**
 * Greedy placement of distinct integers subject to a hexagonal neighbor constraint.
 * @author Gregory Morse
 */
public abstract class HexagonalSpiralPermutation extends Sequence1 {

  private final ArrayList<Z> mValues = new ArrayList<>();
  private final TreeSet<Z> mSkipped = new TreeSet<>();
  private Z mUnused;

  /**
   * Construct the spiral.
   * @param least first available label
   */
  protected HexagonalSpiralPermutation(final long least) {
    mUnused = Z.valueOf(least);
  }

  /**
   * Test a candidate against the earlier adjacent cells.
   * @param candidate number being considered
   * @param neighbors previously occupied neighboring cells
   * @return whether the candidate can be placed
   */
  protected abstract boolean allowed(Z candidate, ArrayList<Z> neighbors);

  /**
   * Test whether any positive label can satisfy the constraint.
   * @param neighbors previously occupied neighboring cells
   * @return whether the search may continue after the unused zero label
   */
  protected boolean positivePossible(final ArrayList<Z> neighbors) {
    return true;
  }

  @Override
  public Z next() {
    final int n = mValues.size();
    final ArrayList<Z> neighbors = new ArrayList<>(6);
    for (final long k : EisensteinSpiralGeometry.neighbors(n)) {
      if (k < n) {
        neighbors.add(mValues.get((int) k));
      }
    }
    final Iterator<Z> it = mSkipped.iterator();
    while (it.hasNext()) {
      final Z candidate = it.next();
      if (allowed(candidate, neighbors)) {
        it.remove();
        mValues.add(candidate);
        return candidate;
      }
    }
    if (!positivePossible(neighbors)) {
      return null;
    }
    while (!allowed(mUnused, neighbors)) {
      mSkipped.add(mUnused);
      mUnused = mUnused.add(1);
    }
    final Z result = mUnused;
    mUnused = mUnused.add(1);
    mValues.add(result);
    return result;
  }
}
