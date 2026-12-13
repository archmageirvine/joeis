package irvine.oeis;

import java.util.HashSet;
import java.util.Set;

import irvine.math.lattice.Lattice;
import irvine.math.z.Z;

/**
 * Counts lattice vertices at each directed or undirected distance from a root.
 * @author Gregory Morse
 */
public class CoordinationShellSequence extends Sequence0 {

  private final Lattice mLattice;
  private final Set<Long> mSeen;
  private Set<Long> mPrevious = Set.of();
  private Set<Long> mCurrent;
  private boolean mFirst = true;

  /**
   * Construct the distance count.
   * @param lattice lattice supplying the edges
   * @param root starting vertex
   * @param directed true if edges need not come in opposite pairs
   */
  protected CoordinationShellSequence(final Lattice lattice, final long root, final boolean directed) {
    mLattice = lattice;
    mSeen = directed ? new HashSet<>() : null;
    mCurrent = Set.of(root);
    if (mSeen != null) {
      mSeen.add(root);
    }
  }

  @Override
  public Z next() {
    if (mFirst) {
      mFirst = false;
    } else {
      final Set<Long> next = new HashSet<>();
      for (final long point : mCurrent) {
        final int degree = mLattice.neighbourCount(point);
        for (int j = 0; j < degree; ++j) {
          final long child = mLattice.neighbour(point, j);
          // In an undirected graph a step from shell d cannot reach a shell below d-1.
          if (mSeen != null ? mSeen.add(child) : !mPrevious.contains(child) && !mCurrent.contains(child)) {
            next.add(child);
          }
        }
      }
      if (mSeen == null) {
        mPrevious = mCurrent;
      }
      mCurrent = next;
    }
    return Z.valueOf(mCurrent.size());
  }
}
