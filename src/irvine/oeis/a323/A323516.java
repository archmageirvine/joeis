package irvine.oeis.a323;

import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A323516 Number of minimum total dominating sets in the n-Sierpinski tetrahedron graph.
 * @author Georg Fischer
 */
public class A323516 extends Sequence1 {

  // Outer vertices 0..3, shared vertices 4..9. In each row the first
  // corner remains external and the others meet the other copies in order.
  private static final int[][] CORNERS = {{0, 4, 5, 6}, {1, 4, 7, 8}, {2, 5, 7, 9}, {3, 6, 8, 9}};
  private static final int SHIFT = 10;

  private static final class Best {
    private final int mSize;
    private Z mCount;

    private Best(final int size, final Z count) {
      mSize = size;
      mCount = count;
    }
  }

  private Map<Integer, Best> mStates = null;

  private void update(final Map<Integer, Best> states, final int key, final int size, final Z count) {
    final Best old = states.get(key);
    if (old == null || size < old.mSize) {
      states.put(key, new Best(size, count));
    } else if (old.mSize == size) {
      old.mCount = old.mCount.add(count);
    }
  }

  // The low bits record membership, the high bits domination by a neighbor.
  private Map<Integer, Best> join(final Map<Integer, Best> partial, final int[] corners, final int shared) {
    final Map<Integer, Best> result = new HashMap<>();
    for (final Map.Entry<Integer, Best> child : mStates.entrySet()) {
      int mask = 0;
      for (int k = 0; k < corners.length; ++k) {
        mask |= ((child.getKey() >>> k) & (1 | (1 << SHIFT))) << corners[k];
      }
      for (final Map.Entry<Integer, Best> entry : partial.entrySet()) {
        final int prev = entry.getKey();
        final int union = prev | mask;
        // A shared vertex now becomes internal: require consistent
        // membership and domination from at least one incident copy.
        if (((prev ^ mask) & shared) == 0 && ((union >>> SHIFT) & shared) == shared) {
          final int key = union & ~(shared | (shared << SHIFT));
          final int size = Math.addExact(entry.getValue().mSize, child.getValue().mSize) - Integer.bitCount(shared & mask);
          update(result, key, size, entry.getValue().mCount.multiply(child.getValue().mCount));
        }
      }
    }
    return result;
  }

  @Override
  public Z next() {
    if (mStates == null) {
      mStates = new HashMap<>();
      for (int set = 0; set < 16; ++set) {
        int dominated = 0;
        for (int t = set; t != 0; t &= t - 1) {
          dominated |= 15 ^ Integer.lowestOneBit(t);
        }
        update(mStates, set | (dominated << SHIFT), Integer.bitCount(set), Z.ONE);
      }
    } else {
      Map<Integer, Best> partial = new HashMap<>();
      partial.put(0, new Best(0, Z.ONE));
      int seen = 0;
      for (final int[] corners : CORNERS) {
        int vertices = 0;
        for (final int v : corners) {
          vertices |= 1 << v;
        }
        partial = join(partial, corners, seen & vertices);
        seen |= vertices;
      }
      mStates = partial;
    }
    final Map<Integer, Best> complete = new HashMap<>();
    for (final Map.Entry<Integer, Best> entry : mStates.entrySet()) {
      if ((entry.getKey() >>> SHIFT) == 15) {
        update(complete, 0, entry.getValue().mSize, entry.getValue().mCount);
      }
    }
    return complete.get(0).mCount;
  }
}
