package irvine.oeis;

import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.memory.MemorySequence;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * Rectangles with a prescribed neighboring sum occurring once or at most once.
 * @author Gregory Morse
 */
public class SinglePairSumArray extends UpperLeftTriangle {

  private final int mColors;
  private final int mSum;
  private final Directions mDirections;
  private final boolean mExact;
  private final Map<Integer, MemorySequence> mStrips = new HashMap<>();

  /**
   * Construct the array in antidiagonal order.
   * @param colors number of letters, starting at zero
   * @param sum prescribed sum
   * @param directions undirected neighbor directions
   * @param exact require exactly one pair rather than at most one
   */
  public SinglePairSumArray(final int colors, final int sum, final Directions directions, final boolean exact) {
    super(1);
    hasRAM(true);
    mColors = colors;
    mSum = sum;
    mDirections = directions;
    mExact = exact;
  }

  @Override
  public Z matrixElement(final int rows, final int cols) {
    // Use the short dimension as width. Only asymmetric neighborhoods
    // need separate strips for the two orientations.
    final Directions dir = rows < cols ? mDirections.transpose() : mDirections;
    final int width = Math.min(rows, cols);
    final int key = dir == mDirections ? width : -width;
    return mStrips.computeIfAbsent(key, k -> MemorySequence.cache(1, new SinglePairSumStrip(width, mColors, mSum, dir, mExact)))
      .a(Math.max(rows, cols));
  }
}
