package irvine.oeis.a255;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A255561 Numbers whose binary representation traces a non-selfcrossing circuit in the honeycomb lattice when each one of its bits, from the most significant to the least significant, is interpreted as a direction to proceed at each vertex.
 * @author Gregory Morse
 */
public class A255561 extends Sequence0 {

  private static final int[] DX = {1, 0, -1, -1, 0, 1};
  private static final int[] DY = {0, 1, 1, 0, -1, -1};
  private final boolean mLowFirst;
  private final boolean mSimple;
  private final int[] mVisited = new int[Long.SIZE];
  private long mN;

  /**
   * Construct the sequence.
   * @param lowFirst read low bits first and ignore the leading one
   * @param simple forbid repeated vertices before the return
   */
  protected A255561(final boolean lowFirst, final boolean simple) {
    mLowFirst = lowFirst;
    mSimple = simple;
    mN = lowFirst ? 0 : -1;
  }

  /** Construct the sequence. */
  public A255561() {
    this(false, true);
  }

  private boolean closed(final long n) {
    final int steps = Long.SIZE - Long.numberOfLeadingZeros(n) - (mLowFirst ? 1 : 0);
    if ((steps & 1) != 0) {
      return false;
    }
    int x = 0;
    int y = 0;
    int dir = 0;
    for (int k = 0; k < steps; ++k) {
      if (mSimple) {
        final int vertex = x * 256 + y;
        for (int j = 0; j < k; ++j) {
          if (mVisited[j] == vertex) {
            return false;
          }
        }
        mVisited[k] = vertex;
      }
      final int bit = mLowFirst ? k : steps - 1 - k;
      dir = (dir + (((n >>> bit) & 1) == 0 ? 1 : 5)) % 6;
      x += DX[dir];
      y += DY[dir];
    }
    return x == 0 && y == 0;
  }

  @Override
  public Z next() {
    while (!closed(++mN)) {
      // Search for a closed walk.
    }
    return Z.valueOf(mN);
  }
}
