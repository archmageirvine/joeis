package irvine.oeis.a403;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A403386 Number of 2n-step walks on the square lattice that return a cube, rolled along the walk, to its starting square in its starting orientation.
 * @author Sean A. Irvine
 */
public class A403386 extends Sequence0 {

  // After Erik Bryant

  // Orientation is represented by (top, north, east).
  private static final int[][] ORIENTATIONS;
  private static final int[][] ROLL = new int[24][4];
  // Position coordinates use 29 bits each; orientation uses 5 bits.
  private static final long MASK = (1L << 29) - 1;

  static {
    final Map<Integer, Integer> index = new HashMap<>();
    final ArrayList<int[]> orientations = new ArrayList<>();
    // Generate all orientations reachable from the initial orientation.
    orientations.add(new int[] {1, 2, 3});
    index.put(123, 0);
    for (int k = 0; k < orientations.size(); ++k) {
      final int[] s = orientations.get(k);
      final int t = s[0];
      final int n = s[1];
      final int e = s[2];
      final int[][] rolled = {
        {7 - n, t, e}, // North
        {n, 7 - t, e}, // South
        {7 - e, n, t}, // East
        {e, n, 7 - t}  // West
      };
      for (int d = 0; d < 4; ++d) {
        final int[] r = rolled[d];
        final int code = 100 * r[0] + 10 * r[1] + r[2];
        if (!index.containsKey(code)) {
          index.put(code, orientations.size());
          orientations.add(r);
        }
      }
    }
    ORIENTATIONS = orientations.toArray(new int[0][]);
    for (int k = 0; k < ORIENTATIONS.length; ++k) {
      final int[] s = ORIENTATIONS[k];
      final int t = s[0];
      final int n = s[1];
      final int e = s[2];
      final int[][] rolled = {
        {7 - n, t, e},
        {n, 7 - t, e},
        {7 - e, n, t},
        {e, n, 7 - t}
      };
      for (int d = 0; d < 4; ++d) {
        final int[] r = rolled[d];
        final int code = 100 * r[0] + 10 * r[1] + r[2];
        ROLL[k][d] = index.get(code);
      }
    }
  }

  // Directions: north, south, east, west.
  private static final int[] DX = {0, 0, 1, -1};
  private static final int[] DY = {1, -1, 0, 0};

  // Pack x, y and orientation into a long.
  private static long encode(final int x, final int y, final int orientation) {
    return (((long) x & MASK) << 34) | (((long) y & MASK) << 5) | orientation;
  }

  private static int decodeX(final long key) {
    final int x = (int) (key >>> 34);
    return (x << 3) >> 3;
  }

  private static int decodeY(final long key) {
    final int y = (int) ((key >>> 5) & MASK);
    return (y << 3) >> 3;
  }

  private Map<Long, Z> mCurrent = new HashMap<>();
  private int mN = -1;

  /** Construct the sequence. */
  public A403386() {
    mCurrent.put(encode(0, 0, 0), Z.ONE);
  }

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ONE;
    }

    // Advance by two rolls.
    for (int step = 0; step < 2; ++step) {
      final Map<Long, Z> next = new HashMap<>();
      for (final Map.Entry<Long, Z> entry : mCurrent.entrySet()) {
        final long key = entry.getKey();
        final int x = decodeX(key);
        final int y = decodeY(key);
        final int orientation = (int) (key & 31);
        final Z count = entry.getValue();
        for (int d = 0; d < 4; ++d) {
          final long newKey = encode(
            x + DX[d],
            y + DY[d],
            ROLL[orientation][d]);
          final Z old = next.get(newKey);
          next.put(newKey, old == null ? count : old.add(count));
        }
      }
      mCurrent = next;
    }
    // Return to the origin with the original orientation.
    return mCurrent.getOrDefault(encode(0, 0, 0), Z.ZERO);
  }
}
