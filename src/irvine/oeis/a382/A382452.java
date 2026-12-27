package irvine.oeis.a382;

import java.util.BitSet;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A382452 Number of self numbers &lt;= 10^n.
 * @author Gregory Morse
 */
public class A382452 extends AbstractSequence {

  private final int mBase;
  private final BitSet mGenerated = new BitSet();
  private int mDigits = 0;
  private int mOverlap = 0;
  private Z mMissing = Z.ZERO;

  /** Construct the sequence. */
  public A382452() {
    this(1, 10);
    next();
  }

  /**
   * Construct the counts starting at the zeroth power.
   * @param offset sequence offset
   * @param base digit base
   */
  protected A382452(final int offset, final int base) {
    super(offset);
    mBase = base;
  }

  @Override
  public Z next() {
    // The b blocks of generators with a fixed leading digit are translates
    // spaced b^m+1 apart. Only adjacent blocks can overlap.
    mMissing = mMissing.multiply(mBase).add((long) (mBase - 1) * mOverlap);
    final int limit = (mBase - 1) * mDigits++ - 2;
    for (int k = limit - mBase + 2; k <= limit; ++k) {
      if (k >= 0) {
        mGenerated.set(k + Functions.DIGIT_SUM.i(mBase, k));
      }
    }
    // Complementing the m digits reflects the upper fringe onto [0,limit].
    int fringe = 0;
    mOverlap = 0;
    for (int j = mGenerated.nextSetBit(0); j >= 0 && j <= limit; j = mGenerated.nextSetBit(j + 1)) {
      ++fringe;
      if (mGenerated.get(limit - j)) {
        ++mOverlap;
      }
    }
    return mMissing.add(1L + fringe);
  }
}
