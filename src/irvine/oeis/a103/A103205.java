package irvine.oeis.a103;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A103205 Write numbers in decimal under each other, then read diagonals in upward direction.
 * @author Georg Fischer
 */
public class A103205 extends AbstractSequence {

  private int mN;
  private int mBase;
  private static final int MAX_RING = 64;
  private final String[] mRing = new String[MAX_RING];
  private int mLen; // length of mRing[mN % MAX_RING]
  private int mLen1; // length of mRing[(mN + 1) % MAX_RING]
  private final StringBuilder mSb = new StringBuilder();

  /** Construct the sequence. */
  public A103205() {
    this(0, 10);
  }

  /**
   * Generic constructor with parameters
   * @param offset first index
   * @param base number base 2, 3, 10 etc.
   */
  public A103205(final int offset, final int base) {
    super(offset);
    mN = offset - 1;
    mBase = base;
    mRing[(mN + 1) % MAX_RING] = Long.toString(mN + 1, base);
    mLen1 = mRing[(mN + 1) % MAX_RING].length();
    // the ring always has valid mRing[n+1], mRing[n] and some mRing[n-i]
  }

  @Override
  public Z next() {
    while (true) {
      ++mN;
      mLen = mLen1;
      mRing[(mN + 1) % MAX_RING] = Long.toString(mN + 1, mBase);
      mLen1 = mRing[(mN + 1) % MAX_RING].length();
      if (mLen == mLen1) { // next is not longer - diagonal starts at mN
        int pos = 0;
        mSb.setLength(0);
        while (pos < mLen) {
          final String cand = mRing[(mN - pos) % MAX_RING];
          mSb.append(cand.charAt(pos - (mLen - cand.length())));
          ++pos;
        }
        return new Z(mSb.toString(), mBase);
      } // else skip this mN
    }
  }
}
