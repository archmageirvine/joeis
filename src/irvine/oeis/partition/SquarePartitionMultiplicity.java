package irvine.oeis.partition;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * Numbers with a prescribed number of unordered representations by nonnegative squares.
 * @author Gregory Morse
 */
public class SquarePartitionMultiplicity extends FiniteSequence {

  private static List<Z> solutions(final int parts, final int target) {
    if (parts < 5 || target < 1) {
      throw new IllegalArgumentException();
    }
    // For n >= (5t)^2, subtract each of 0^2,...,(5t)^2 and use Lagrange's
    // four-square theorem. Each five-square partition arises at most five
    // times, giving more than t partitions even before padding with zeros.
    final int limit = Math.multiplyExact(25, Math.multiplyExact(target, target));
    final int[][] count = new int[parts + 1][limit];
    count[0][0] = 1;
    for (int k = 0; k < 5 * target; ++k) {
      final int square = k * k;
      for (int j = 1; j <= parts; ++j) {
        for (int n = square; n < limit; ++n) {
          count[j][n] = Math.min(target + 1, count[j][n] + count[j - 1][n - square]);
        }
      }
    }
    final List<Z> res = new ArrayList<>();
    for (int n = 0; n < limit; ++n) {
      if (count[parts][n] == target) {
        res.add(Z.valueOf(n));
      }
    }
    return res;
  }

  /**
   * Construct the sequence.
   * @param parts number of squares, at least five
   * @param target required number of partitions
   */
  protected SquarePartitionMultiplicity(final int parts, final int target) {
    super(1, FINITE, solutions(parts, target));
  }
}
