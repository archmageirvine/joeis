package irvine.oeis.a087;

import java.util.HashSet;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.util.array.LongDynamicByteArray;
import irvine.util.array.LongDynamicLongArray;

/**
 * A087725 Maximum number of moves required for the n X n generalization of the sliding block 15-puzzle (or fifteen-puzzle).
 * @author Sean A. Irvine
 */
public class A087725 extends Sequence1 {

  // Only feasible for n <= 3

  private int mN = 0;

  private int bfs(final int n) {
    final int cells = n * n;

    // Precompute the possible moves for each blank position.
    final int[][] adj = new int[cells][4];
    final int[] degree = new int[cells];

    for (int p = 0; p < cells; ++p) {
      final int r = p / n;
      final int c = p % n;
      if (r > 0) {
        adj[p][degree[p]++] = p - n;
      }
      if (r + 1 < n) {
        adj[p][degree[p]++] = p + n;
      }
      if (c > 0) {
        adj[p][degree[p]++] = p - 1;
      }
      if (c + 1 < n) {
        adj[p][degree[p]++] = p + 1;
      }
    }

    // Encode the solved board: 1, 2, ..., cells-1, 0.
    long start = 0;
    for (int k = 0; k < cells - 1; ++k) {
      start |= (long) (k + 1) << (4 * k);
    }

    // BFS queue.
    final LongDynamicLongArray queue = new LongDynamicLongArray();
    final LongDynamicByteArray blanks = new LongDynamicByteArray();
    final LongDynamicByteArray depths = new LongDynamicByteArray();
    final HashSet<Long> seen = new HashSet<>();
    queue.set(0, start);
    blanks.set(0, (byte) (cells - 1));
    seen.add(start);
    int head = 0;
    int tail = 1;
    int maxDepth = 0;
    while (head < tail) {
      final long state = queue.get(head);
      final int blank = blanks.get(head) & 0xFF;
      final int depth = depths.get(head) & 0xFF;
      ++head;
      final int shiftBlank = 4 * blank;
      final long blankValue = (state >>> shiftBlank) & 15;
      for (int j = 0; j < degree[blank]; ++j) {
        final int target = adj[blank][j];
        final int shiftTarget = 4 * target;
        final long tile = (state >>> shiftTarget) & 15;
        // Swap the blank and the adjacent tile.
        final long diff = (blankValue ^ tile);
        final long next = state ^ (diff << shiftBlank) ^ (diff << shiftTarget);
        if (seen.add(next)) {
          final int newDepth = depth + 1;
          queue.set(tail, next);
          blanks.set(tail, (byte) target);
          depths.set(tail, (byte) newDepth);
          ++tail;
          maxDepth = Math.max(maxDepth, newDepth);
        }
      }
    }
    return maxDepth;
  }

  @Override
  public Z next() {
    return ++mN == 1 ? Z.ZERO : Z.valueOf(bfs(mN));
  }
}
