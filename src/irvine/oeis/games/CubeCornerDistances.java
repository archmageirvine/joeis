package irvine.oeis.games;

import java.util.ArrayList;
import java.util.BitSet;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import irvine.oeis.FiniteSequence;

/**
 * Distances on Rubik cube coordinates too large for a set of sticker arrays.
 * @author Gregory Morse
 */
public class CubeCornerDistances extends FiniteSequence {

  // Corners URF UFL ULB UBR DFR DLF DBL DRB. For each clockwise
  // turn of U R F D L B each listed corner takes its successor's cubie.
  private static final int[][] CYCLES = {
    {0, 3, 2, 1}, {0, 4, 7, 3}, {0, 1, 5, 4}, {4, 5, 6, 7}, {1, 2, 6, 5}, {2, 3, 7, 6}
  };
  // U and R permute seven edges, sharing just edge 0, without flips.
  private static final int[][] EDGES = {{0, 1, 2, 3}, {0, 4, 5, 6}};

  private static int turn(final int state, final int[] cycle, final int twist) {
    int result = state;
    for (int k = 0; k < 4; ++k) {
      final int shift = 3 * cycle[k];
      final int value = (state >>> (3 * cycle[(k + 1) % 4])) & 7;
      final int delta = (k & 1) == 0 ? twist : -twist;
      final int next = twist == 0 ? value : (value + delta + 3) % 3;
      result = (result & ~(7 << shift)) | (next << shift);
    }
    return result;
  }

  // Number just the reachable values of a coordinate and tabulate its transitions.
  private static int[][] transitions(final int[][] cycles, final int faces, final int powers, final boolean orientation) {
    int start = 0;
    if (!orientation) {
      for (int i = 0; i < 8; ++i) {
        start |= i << (3 * i);
      }
    }
    final Map<Integer, Integer> index = new HashMap<>();
    final List<Integer> states = new ArrayList<>();
    final List<int[]> table = new ArrayList<>();
    states.add(start);
    index.put(start, 0);
    for (int i = 0; i < states.size(); ++i) {
      final int[] row = new int[faces * powers];
      table.add(row);
      for (int f = 0; f < faces; ++f) {
        int state = states.get(i);
        // U and D preserve twists; side turns alternate +1 and -1.
        final int twist = !orientation || f % 3 == 0 ? 0 : f == 1 ? 2 : 1;
        for (int p = 1; p <= 3; ++p) {
          state = turn(state, cycles[f], twist);
          final int column = p == 1 ? 0 : p == 3 ? 1 : 2;
          if (column < powers) {
            if (index.putIfAbsent(state, states.size()) == null) {
              states.add(state);
            }
            row[f * powers + column] = index.get(state);
          }
        }
      }
    }
    return table.toArray(new int[0][]);
  }

  private static int[] distances(final int faces, final int powers) {
    final int[][] perm = transitions(CYCLES, faces, powers, false);
    final int[][] twist = transitions(CYCLES, faces, powers, true);
    final int[][] edge = faces == 2 ? transitions(EDGES, faces, powers, false) : new int[1][faces * powers];
    final int size = perm.length * edge.length * twist.length;
    final BitSet seen = new BitSet(size);
    BitSet layer = new BitSet(size);
    BitSet next = new BitSet(size);
    layer.set(0);
    final List<Integer> counts = new ArrayList<>();
    while (!layer.isEmpty()) {
      counts.add(layer.cardinality());
      seen.or(layer);
      // In the full corner group every coordinate pair is reachable, and
      // moves are reversible. On dense layers scan the as yet unseen pairs
      // instead, stopping at their first neighbor in the current layer.
      final boolean reverse = faces == 6 && 4 * layer.cardinality() > size - seen.cardinality();
      final BitSet scan = reverse ? seen : layer;
      for (int i = reverse ? scan.nextClearBit(0) : scan.nextSetBit(0); i >= 0 && i < size;
           i = reverse ? scan.nextClearBit(i + 1) : scan.nextSetBit(i + 1)) {
        final int top = i / twist.length;
        final int[] a = perm[top / edge.length];
        final int[] b = edge[top % edge.length];
        final int[] c = twist[i % twist.length];
        for (int m = 0; m < a.length; ++m) {
          final int target = (a[m] * edge.length + b[m]) * twist.length + c[m];
          if (!reverse) {
            next.set(target);
          } else if (layer.get(target)) {
            next.set(i);
            break;
          }
        }
      }
      next.andNot(seen);
      final BitSet old = layer;
      layer = next;
      next = old;
      next.clear();
    }
    return counts.stream().mapToInt(Integer::intValue).toArray();
  }

  /**
   * Construct the sequence.
   * @param faces 2 for U and R with edges, 3 to fix one corner on the pocket cube, 6 for all corners
   * @param powers 1 for clockwise, 2 for both directions, 3 to include half turns
   */
  protected CubeCornerDistances(final int faces, final int powers) {
    super(0, FINITE, distances(faces, powers));
  }
}
