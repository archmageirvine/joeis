package irvine.oeis;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import irvine.math.z.Z;

/**
 * Matchings of a Cartesian product of a fixed rectangular grid with a path.
 * Both grid directions may have periodic boundary conditions.
 * @author Gregory Morse
 */
public class GridMatchingSequence extends Sequence0 {

  private final List<Integer> mEdges = new ArrayList<>();
  private final Z[] mCounts;
  private boolean mFirst = true;

  /**
   * Construct the sequence.
   * @param rows rows in a layer
   * @param cols columns in a layer
   * @param periodic close each nontrivial direction into a cycle
   */
  protected GridMatchingSequence(final int rows, final int cols, final boolean periodic) {
    mCounts = new Z[1 << (rows * cols)];
    Arrays.fill(mCounts, Z.ZERO);
    mCounts[0] = Z.ONE;
    for (int k = 0; k < rows * cols; ++k) {
      if (k % cols != 0) {
        mEdges.add((1 << k) | (1 << (k - 1)));
      } else if (periodic && cols > 2) {
        mEdges.add((1 << k) | (1 << (k + cols - 1)));
      }
      if (k >= cols) {
        mEdges.add((1 << k) | (1 << (k - cols)));
      } else if (periodic && rows > 2) {
        mEdges.add((1 << k) | (1 << (k + (rows - 1) * cols)));
      }
    }
  }

  @Override
  public Z next() {
    if (mFirst) {
      mFirst = false;
      return Z.ONE;
    }
    // A set bit marks a matched vertex. Add each internal edge if both ends are free.
    for (final int edge : mEdges) {
      for (int s = 0; s < mCounts.length; ++s) {
        if ((s & edge) == 0) {
          mCounts[s | edge] = mCounts[s | edge].add(mCounts[s]);
        }
      }
    }
    // Only a free vertex can be matched to the next layer.
    for (int bit = 1; bit < mCounts.length; bit <<= 1) {
      for (int s = 0; s < mCounts.length; ++s) {
        if ((s & bit) == 0) {
          final Z free = mCounts[s];
          mCounts[s] = free.add(mCounts[s | bit]);
          mCounts[s | bit] = free;
        }
      }
    }
    return mCounts[0];
  }
}
