package irvine.oeis.recur;

import java.util.BitSet;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.AbstractSequence;

/**
 * Counts unordered sums of two coprime terms of an increasing positive sequence.
 * @author Gregory Morse
 */
public class CoprimePairSums extends AbstractSequence {

  private final Sequence mSupport;
  private final BitSet mMembers = new BitSet();
  private Z mNext;
  private int mN;

  /**
   * Choose the summands.
   * @param offset first sequence index
   * @param support increasing sequence of allowed positive summands
   */
  protected CoprimePairSums(final int offset, final Sequence support) {
    super(offset);
    mN = offset - 1;
    mSupport = support;
    mNext = mSupport.next();
  }

  @Override
  public Z next() {
    ++mN;
    while (mNext != null && mNext.compareTo(mN) < 0) {
      mMembers.set(mNext.intValueExact());
      mNext = mSupport.next();
    }
    int count = 0;
    for (int k = mMembers.nextSetBit(1); k >= 0 && k <= mN / 2; k = mMembers.nextSetBit(k + 1)) {
      if (mMembers.get(mN - k) && Functions.GCD.i(k, mN - k) == 1) {
        ++count;
      }
    }
    return Z.valueOf(count);
  }
}
