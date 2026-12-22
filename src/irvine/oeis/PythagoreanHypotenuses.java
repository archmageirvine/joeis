package irvine.oeis;

import irvine.factor.util.SegmentedMultiplicativeSieve;
import irvine.math.z.Z;

/**
 * Hypotenuses of exactly a given number of integer right triangles.
 * @author Gregory Morse
 */
public class PythagoreanHypotenuses extends Sequence1 {

  private static final int BLOCK_SIZE = 1 << 16;
  private final SegmentedMultiplicativeSieve mSieve = new SegmentedMultiplicativeSieve(BLOCK_SIZE, (p, e) -> (p & 3) == 1 ? 2 * e + 1 : 1);
  private final long mTarget;
  private long mStart = 1 - BLOCK_SIZE;
  private int mPosition = BLOCK_SIZE;

  /**
   * Construct the sequence.
   * @param triangles required number of triangles
   */
  protected PythagoreanHypotenuses(final int triangles) {
    // The local product counts a degenerate pair and two orders of each positive pair.
    mTarget = 2L * triangles + 1;
  }

  @Override
  public Z next() {
    while (true) {
      if (mPosition == BLOCK_SIZE) {
        mStart = Math.addExact(mStart, BLOCK_SIZE);
        mSieve.sieve(mStart, 1);
        mPosition = 0;
      }
      if (mSieve.value(mPosition++) == mTarget) {
        return Z.valueOf(mStart + mPosition - 1);
      }
    }
  }
}
