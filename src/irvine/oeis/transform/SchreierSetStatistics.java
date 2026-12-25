package irvine.oeis.transform;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;
import irvine.oeis.a355.A355489;
import irvine.oeis.a371.A371176;

/**
 * Elements or sums of the nonempty Schreier sets encoded by A371176.
 * @author Gregory Morse
 */
public class SchreierSetStatistics extends Sequence1 {

  /** Projection from each set. */
  protected enum Mode {
    /** List elements in increasing order. */
    ASCENDING,
    /** List elements in decreasing order. */
    DESCENDING,
    /** Sum the elements. */
    SUM
  }

  private final Sequence mSource;
  private final Mode mMode;
  private final boolean mMaximal;
  private Z mBits = Z.ZERO;

  /**
   * Construct the sequence.
   * @param mode projection from each set
   * @param maximal true to restrict to maximal Schreier sets
   */
  protected SchreierSetStatistics(final Mode mode, final boolean maximal) {
    mMode = mode;
    mMaximal = maximal;
    mSource = maximal ? new A355489() : new A371176();
    if (maximal) {
      mBits = Z.ONE;
    }
  }

  @Override
  public Z next() {
    if (mBits.isZero()) {
      mBits = mSource.next();
      if (mMaximal) {
        mBits = mBits.multiply2();
      }
    }
    if (mMode == Mode.SUM) {
      long sum = 0;
      while (!mBits.isZero()) {
        final int k = mBits.getLowestSetBit();
        sum += k + 1L;
        mBits = mBits.clearBit(k);
      }
      return Z.valueOf(sum);
    }
    final int k = mMode == Mode.DESCENDING ? mBits.bitLength() - 1 : mBits.getLowestSetBit();
    mBits = mBits.clearBit(k);
    return Z.valueOf(k + 1L);
  }
}
