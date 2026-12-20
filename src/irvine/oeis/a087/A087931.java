package irvine.oeis.a087;

import java.nio.IntBuffer;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A087931 Number of ways of arranging the numbers 1 ... 10n into a 10 X n array so there is exactly one local maximum.
 * @author Georg Fischer
 */
public class A087931 extends LambdaSequence {

  // Insert cells in row order, choosing each new rank among all ranks
  // seen so far. A negative frontier rank has a larger neighbor already.
  static Z count(final int rows, final int cols) {
    final int width = Math.min(rows, cols);
    final int size = Math.multiplyExact(rows, cols);
    Map<IntBuffer, Z> counts = new HashMap<>();
    counts.put(IntBuffer.allocate(width), Z.ONE);
    for (int k = 0; k < size; ++k) {
      final int c = k % width;
      final Map<IntBuffer, Z> next = new HashMap<>();
      for (final Map.Entry<IntBuffer, Z> e : counts.entrySet()) {
        final int[] ranks = e.getKey().array();
        final int above = ranks[c];
        final int left = c == 0 ? 0 : ranks[c - 1];
        // Once the maximum has left the frontier, it must stay maximal.
        int limit = k;
        for (final int r : ranks) {
          if (r == k) {
            ++limit;
            break;
          }
        }
        // The cell above loses its last opportunity for a higher neighbor.
        for (int rank = above > 0 && above < k ? above + 1 : 1; rank <= limit; ++rank) {
          final int[] row = ranks.clone();
          for (int j = 0; j < width; ++j) {
            if (row[j] >= rank) {
              ++row[j];
            } else if (row[j] <= -rank) {
              --row[j];
            }
          }
          if (left > 0 && left < rank) {
            row[c - 1] = -left;
          }
          row[c] = Math.abs(above) >= rank || Math.abs(left) >= rank ? -rank : rank;
          next.merge(IntBuffer.wrap(row), e.getValue(), Z::add);
        }
      }
      counts = next;
    }
    Z sum = Z.ZERO;
    for (final Map.Entry<IntBuffer, Z> e : counts.entrySet()) {
      if (Arrays.stream(e.getKey().array()).noneMatch(r -> r > 0 && r < size)) {
        sum = sum.add(e.getValue());
      }
    }
    return sum;
  }

  /**
   * Construct the sequence.
   * @param rows number of rows
   */
  protected A087931(final int rows) {
    super(1, n -> count(rows, Math.toIntExact(n)));
  }

  /** Construct the sequence. */
  public A087931() {
    this(10);
  }
}
