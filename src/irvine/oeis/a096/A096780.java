package irvine.oeis.a096;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A096780 Inverse of A075383.
 * @author Gregory Morse
 */
public class A096780 extends Sequence1 {

  private final boolean mSquare;
  private long[] mPositions = new long[1];
  private int mN = 0;

  /**
   * Construct the sequence.
   * @param square use square rather than triangular block boundaries
   */
  protected A096780(final boolean square) {
    mSquare = square;
  }

  /** Construct the sequence. */
  public A096780() {
    this(false);
  }

  @Override
  public Z next() {
    if (++mN == mPositions.length) {
      mPositions = new long[2 * mN];
      // Each block takes the first unused multiples of d. Larger multiples
      // cannot affect positions below the current value cutoff.
      long pos = 1;
      for (int d = 1; d < mPositions.length; ++d) {
        final long end = pos + (mSquare ? 2L * d + 1 : d);
        for (int k = d; k < mPositions.length && pos < end; k += d) {
          if (mPositions[k] == 0) {
            mPositions[k] = pos++;
          }
        }
        pos = end;
      }
    }
    return Z.valueOf(mPositions[mN]);
  }
}
